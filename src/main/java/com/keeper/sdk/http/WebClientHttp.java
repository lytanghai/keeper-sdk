package com.keeper.sdk.http;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.ratelimiter.RateLimiterRegistry;
import io.github.resilience4j.reactor.circuitbreaker.operator.CircuitBreakerOperator;
import io.github.resilience4j.reactor.ratelimiter.operator.RateLimiterOperator;
import io.github.resilience4j.reactor.retry.RetryOperator;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
public class WebClientHttp {

    private final WebClient webClient;
    private final CircuitBreakerRegistry circuitBreakerRegistry;
    private final RetryRegistry retryRegistry;
    private final RateLimiterRegistry rateLimiterRegistry;

    public  <T, R> Mono<R> executePost(String uri, T body, Class<R> responseType, String functionName) {
        return decorateWithResilience(
                webClient.post()
                        .uri(uri)
                        .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                        .bodyValue(body)
                        .retrieve()
                        .bodyToMono(responseType),
                functionName
        );
    }

    private <T> Mono<T> decorateWithResilience(Mono<T> mono, String functionName) {
        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker(functionName);
        Retry retry = retryRegistry.retry(functionName);
        RateLimiter rateLimiter = rateLimiterRegistry.rateLimiter(functionName);

        configureCircuitBreakerEvents(circuitBreaker, functionName);
        configureRetryEvents(retry, functionName);
        configureRateLimiterEvents(rateLimiter, functionName);

        return mono
                .transform(CircuitBreakerOperator.of(circuitBreaker))
                .transform(RetryOperator.of(retry))
                .transform(RateLimiterOperator.of(rateLimiter));
    }

    private void configureCircuitBreakerEvents(CircuitBreaker circuitBreaker, String functionName) {
        circuitBreaker.getEventPublisher()
                .onSuccess(event -> log.info("[{}] Call success via circuit breaker", functionName))
                .onError(event -> log.error("[{}] Call failed via circuit breaker: {}",
                        functionName, event.getThrowable().getMessage()))
                .onStateTransition(event -> log.info("[{}] Circuit breaker state changed from {} to {}",
                        functionName,
                        event.getStateTransition().getFromState(),
                        event.getStateTransition().getToState()));
    }

    private void configureRetryEvents(Retry retry, String functionName) {
        retry.getEventPublisher()
                .onRetry(event -> log.info("[{}] Retry attempt {} of {}",
                        functionName,
                        event.getNumberOfRetryAttempts(),
                        retry.getRetryConfig().getMaxAttempts()))
                .onSuccess(event -> log.info("[{}] Call succeeded after {} retry attempts",
                        functionName,
                        event.getNumberOfRetryAttempts()))
                .onError(event -> log.error("[{}] Call failed after {} retry attempts",
                        functionName,
                        event.getNumberOfRetryAttempts()));
    }

    private void configureRateLimiterEvents(RateLimiter rateLimiter, String functionName) {
        rateLimiter.getEventPublisher()
                .onSuccess(event -> log.debug("[{}] Rate limiter allowed call", functionName))
                .onFailure(event -> log.warn("[{}] Rate limiter blocked call", functionName));
    }
}
