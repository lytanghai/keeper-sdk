package com.keeper.sdk.config;


import com.keeper.sdk.config.properties.ResilienceProperties;
import com.keeper.sdk.config.properties.ServiceProperties;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.ratelimiter.RateLimiterConfig;
import io.github.resilience4j.ratelimiter.RateLimiterRegistry;
import io.github.resilience4j.retry.RetryConfig;
import io.github.resilience4j.retry.RetryRegistry;
import java.time.Duration;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class ResilienceConfig {

    private final ServiceProperties props;

    @Bean
    public CircuitBreakerRegistry circuitBreakerRegistry(ResilienceProperties props) {

        CircuitBreakerRegistry registry = CircuitBreakerRegistry.ofDefaults();

        props.getCircuitBreaker().getInstances()
                .forEach((name, configProps) -> {

                    CircuitBreakerConfig config = CircuitBreakerConfig.custom()
                            .failureRateThreshold(configProps.getFailureRateThreshold())
                            .slidingWindowSize(configProps.getSlidingWindowSize())
                            .minimumNumberOfCalls(configProps.getMinimumNumberOfCalls())
                            .waitDurationInOpenState(
                                    Duration.ofSeconds(configProps.getWaitDurationInOpenState()))
                            .permittedNumberOfCallsInHalfOpenState(
                                    configProps.getPermittedNumberOfCallsInHalfOpenState())
                            .automaticTransitionFromOpenToHalfOpenEnabled(
                                    configProps.isAutomaticTransitionFromOpenToHalfOpenEnabled())
                            .build();

                    registry.circuitBreaker(name, config);
                });

        return registry;
    }

    @Bean
    public RetryRegistry retryRegistry(ResilienceProperties props) {

        RetryRegistry registry = RetryRegistry.ofDefaults();

        props.getRetry().getInstances()
                .forEach((name, retryProps) -> {

                    RetryConfig config = RetryConfig.custom()
                            .maxAttempts(retryProps.getMaxAttempts())
                            .waitDuration(Duration.ofMillis(retryProps.getWaitDuration()))
                            .retryExceptions(Exception.class)
                            .build();

                    registry.retry(name, config);
                });

        return registry;
    }

    @Bean
    public RateLimiterRegistry rateLimiterRegistry(ResilienceProperties props) {

        RateLimiterRegistry registry = RateLimiterRegistry.ofDefaults();

        props.getRateLimiter().getInstances()
                .forEach((name, rlProps) -> {

                    RateLimiterConfig config = RateLimiterConfig.custom()
                            .limitForPeriod(rlProps.getLimitForPeriod())
                            .limitRefreshPeriod(Duration.ofSeconds(rlProps.getLimitRefreshPeriod()))
                            .timeoutDuration(Duration.ofMillis(rlProps.getTimeoutDuration()))
                            .build();

                    registry.rateLimiter(name, config);
                });

        return registry;
    }

}
