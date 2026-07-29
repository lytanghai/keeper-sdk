package com.keeper.sdk.http;

import com.keeper.sdk.dto.response.ResponseBuilder;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.reactor.circuitbreaker.operator.CircuitBreakerOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Service
public class RestWebServiceProvider {

    private final WebClient restWebClient;

    @Autowired
    private CircuitBreakerRegistry circuitBreakerRegistry;

    public RestWebServiceProvider(WebClient restWebClient) {
        this.restWebClient = restWebClient;
    }
    public Mono<Object> sendGetRequest(String endpointUri, int timeoutMillis) {
        log.debug("Sending Restful request to endpoint: {}", endpointUri);
        return restWebClient.get()
                .uri(endpointUri)
                .retrieve()
                .bodyToMono(Object.class)
                .timeout(Duration.ofMillis(timeoutMillis))
                .onErrorResume(TimeoutException.class, ex -> {
                    log.error("request timed out after {} ms", timeoutMillis, ex);
                    return Mono.error(new Exception(String.format("Flexcube service timeout %d ms", timeoutMillis)));
                });
    }

    public <T, R> Mono<ResponseBuilder<R>> sendPostRequest(
            String endpointUri,
            T body,
            int timeoutMillis,
            Class<R> responseType) {

        Mono<R> requestMono = restWebClient.post()
                .uri(endpointUri)
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(responseType)
                .timeout(Duration.ofMillis(timeoutMillis));


        return requestMono.map(data -> new ResponseBuilder<R>(
                        "SUCCESS_200",
                        null,
                        "",
                        null,
                        data))
                .onErrorResume(ex -> {
                    log.error("POST request failed for {}: {}", endpointUri, ex.getMessage(), ex);
                    return Mono.just(new ResponseBuilder<R>(
                            "ERROR_500",
                            "ERROR",
                            "Service call failed",
                            ex.getMessage(),
                            null));}
                );
    }

    public <R> Mono<ResponseBuilder<R>> sendPostRequestForm(
            String endpointUri,
            MultiValueMap<String, String> formData,
            int timeoutMillis,
            Class<R> responseType) {

        Mono<R> requestMono = restWebClient.post()
                .uri(endpointUri)
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .bodyToMono(responseType)
                .timeout(Duration.ofMillis(timeoutMillis));

        return requestMono.map(data -> new ResponseBuilder<R>(
                        "SUCCESS_200",
                        null,
                        "SUCCESS",
                        null,
                        data))
                .onErrorResume(ex -> {
                    log.error("POST request failed for {}: {}", endpointUri, ex.getMessage(), ex);
                    return Mono.just(new ResponseBuilder<R>(
                            "ERROR_500",
                            "ERROR",
                            "Service call failed",
                            ex.getMessage(),
                            null));
                });
    }

//    -------------------------------------------------------------------------------------
    private <R> ResponseBuilder<R> buildSuccessResponse(R data) {
        return new ResponseBuilder<>(
                "SUCCESS_200",
                null,
                "SUCCESS",
                null,
                data
        );
    }

    public <T, R> Mono<ResponseBuilder<R>> sendPostRequestWithRetry(
            String endpointUri,
            int timeoutMillis,
            T body,
            String circuitBreakerName,
            String token,
            int maxRetries,
            int retryDelayMillis,
            Class<R> responseType) {

        log.info("========================================");
        log.info("Starting request with configuration: CircuitBreaker Name: {}", circuitBreakerName);
        log.info("[CONFIG] Endpoint: {} , Timeout: {}ms ({} seconds) / Max Retries: {}" , endpointUri, timeoutMillis, timeoutMillis / 1000, maxRetries);
        log.info("[CONFIG] Retry Delay: {}ms ({} seconds)", retryDelayMillis, retryDelayMillis / 1000);
        log.info("========================================");

        AtomicReference<CircuitBreaker> circuitBreakerRef = new AtomicReference<>();
        if (circuitBreakerName != null && !circuitBreakerName.isBlank()) {
            circuitBreakerRef.set(circuitBreakerRegistry.circuitBreaker(circuitBreakerName));
            log.info("CircuitBreaker '{}' initial state: {}", circuitBreakerName, circuitBreakerRef.get().getState());
        }

        // Track attempts
        AtomicInteger attemptNumber = new AtomicInteger(0);

        Mono<R> requestMono = Mono.defer(() -> {
            int currentAttempt = attemptNumber.get();
            int attemptDisplay = currentAttempt + 1;

            log.info(">>> ATTEMPT #{} STARTING at {}", attemptDisplay, java.time.LocalTime.now());

            return restWebClient.post()
                    .uri(endpointUri)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(responseType)
                    .timeout(Duration.ofMillis(timeoutMillis))
                    .doOnSubscribe(s -> log.info(">>>HTTP request sent for attempt #{}", attemptDisplay))
                    .doOnSuccess(response -> log.info(">>>Attempt #{} SUCCEEDED", attemptDisplay))
                    .doOnError(error -> log.info(">>>Attempt #{} FAILED: {}", attemptDisplay, error.getClass().getSimpleName()))
                    .onErrorMap(throwable -> {
                        if (throwable instanceof TimeoutException) {
                            return new TimeoutException(
                                    String.format("Request timed out after %d ms (attempt #%d)", timeoutMillis, attemptDisplay)
                            );
                        }
                        return throwable;
                    });
        });

        if (circuitBreakerRef.get() != null) {
            requestMono = requestMono.transformDeferred(CircuitBreakerOperator.of(circuitBreakerRef.get()));
        }

        requestMono = requestMono
                .retryWhen(Retry.fixedDelay(maxRetries, Duration.ofMillis(retryDelayMillis))
                        .filter(throwable -> {
                            boolean shouldRetry = throwable instanceof TimeoutException ||
                                    throwable instanceof WebClientRequestException ||
                                    (throwable instanceof WebClientResponseException ex && ex.getStatusCode().is5xxServerError());

                            log.info(">>>Retry filter: exception={}, shouldRetry={}",
                                    throwable.getClass().getSimpleName(), shouldRetry);
                            return shouldRetry;
                        })
                        .doBeforeRetry(retrySignal -> {
                            int nextAttempt = (int) (retrySignal.totalRetries() + 1);
                            attemptNumber.set(nextAttempt);

                            CircuitBreaker.State state = circuitBreakerRef.get() != null ?
                                    circuitBreakerRef.get().getState() : null;

                            log.info(">>>RETRY #{} TRIGGERED with Failure reason: {}", nextAttempt, retrySignal.failure().getMessage());
                            log.info(">>>Waiting {} seconds before next attempt", retryDelayMillis / 1000);
                            log.info(">>>CircuitBreaker state: {}", state);
                            log.info(">>>Next attempt will start at: {}",
                                    java.time.LocalTime.now().plusSeconds(retryDelayMillis / 1000));
                        })
                        .doAfterRetry(retrySignal -> {
                            log.info(">>>Retry #{} delay completed, preparing next attempt",
                                    retrySignal.totalRetries());
                        })
                )
                .doOnSuccess(response -> {
                    log.info("===== FINAL SUCCESS after {} attempts", attemptNumber.get() + 1);
                    log.info("===== FINAL response: {}", response);
                })
                .doOnError(error -> {
                    log.error("===== FINAL FAILURE after {} attempts", attemptNumber.get() + 1);
                    log.error("===== FINAL FAILURE after {} attemptsFinal error: {}", error.getMessage());
                });

        // Step 6: Map response and handle errors
        return requestMono
                .map(this::buildSuccessResponse)
                .onErrorResume(ex -> {
                    log.error("Building error response after all retries exhausted", ex);
                    return buildErrorResponse(ex, circuitBreakerRef.get());
                });
    }

    private <R> Mono<ResponseBuilder<R>> buildErrorResponse(Throwable ex, CircuitBreaker cb) {
        String state = cb != null ? cb.getState().name() : "Circuit Breaker Unavailable";
        Map<String, Object> stateData = Map.of(
                "circuit_state", state
        );

        if (ex instanceof CallNotPermittedException) {
            return Mono.just(new ResponseBuilder<>(
                    "503",
                    null,
                    "CircuitBreaker OPEN",
                    null,
                    (R) stateData
            ));
        }

        return Mono.just(new ResponseBuilder<>(
               "500",
                "ERROR",
                "Failed to request to http 5xx",
                ex.getMessage(),
                null
        ));
    }
}
