package com.keeper.sdk.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

@Slf4j
@Service
public class RestWebServiceProvider {

    private final WebClient restWebClient;

    public RestWebServiceProvider(@Qualifier("webClientRestWebServiceWithTimeout") WebClient restWebClient) {
        this.restWebClient = restWebClient;
    }

    public Mono<Object> sendRestGetRequest(String endpointUri, int timeoutMillis) {
        log.debug("Sending Restful request to endpoint: {}", endpointUri);
        return restWebClient.get()
                .uri(endpointUri)
                .retrieve()
                .bodyToMono(Object.class)
                .timeout(Duration.ofMillis(timeoutMillis))
                .onErrorResume(TimeoutException.class, ex -> {
                    log.error("Restful request timed out after {} ms", timeoutMillis, ex);
                    return Mono.error(new Exception(String.format("Service timeout %d ms", timeoutMillis)));
                });
    }

    public Mono<Object> sendRestPostRequest(String endpointUri, Object payload, int timeoutMillis) {
        log.debug("Sending request to endpoint: {}", endpointUri);
        return Mono.defer(() ->
                        restWebClient.post()
                                .uri(endpointUri)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .bodyValue(payload)
                                .retrieve()
                                .bodyToMono(Object.class)
                )
                .timeout(Duration.ofMillis(timeoutMillis))
                .doOnError(e -> log.error("Request failed to fc ", e))
                .onErrorMap(TimeoutException.class,
                        ex -> new Exception(
                                String.format("Service timeout %d ms", timeoutMillis)
                        )
                );
    }

    public Mono<String> sendRestPostRequestStr(String endpointUri, Object payload, int timeoutMillis) {
        log.debug("Sending request to endpoint: {}", endpointUri);
        return Mono.defer(() ->
                        restWebClient.post()
                                .uri(endpointUri)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .bodyValue(payload)
                                .retrieve()
                                .bodyToMono(String.class)
                )
                .timeout(Duration.ofMillis(timeoutMillis))
                .doOnError(e -> log.error("Request failed to fc ", e))
                .onErrorMap(TimeoutException.class,
                        ex -> new Exception(
                                String.format("Service timeout %d ms", timeoutMillis)
                        )
                );
    }
}
