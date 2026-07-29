package com.keeper.sdk.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@ConfigurationProperties(prefix = "resilience")
@Data
@Component
public class ResilienceProperties {

    private Boolean enabled = false; // default to false
    private CircuitBreakerProperties circuitBreaker;
    private RetryProperties retry;
    private RateLimiterProperties rateLimiter;

    @Data
    public static class CircuitBreakerProperties {
        private Map<String, CircuitBreakerInstance> instances = new HashMap<>();
    }

    @Data
    public static class CircuitBreakerInstance {
        private boolean enabled = false;
        private float failureRateThreshold;
        private int slidingWindowSize;
        private int minimumNumberOfCalls;
        private int waitDurationInOpenState;
        private int permittedNumberOfCallsInHalfOpenState;
        private boolean automaticTransitionFromOpenToHalfOpenEnabled;
    }

    @Data
    public static class RetryProperties {
        private Map<String, RetryInstance> instances = new HashMap<>();
    }

    @Data
    public static class RetryInstance {
        private int maxAttempts;
        private long waitDuration;
    }

    @Data
    public static class RateLimiterProperties {
        private Map<String, RateLimiterInstance> instances = new HashMap<>();
    }

    @Data
    public static class RateLimiterInstance {
        private int limitForPeriod;
        private int limitRefreshPeriod;
        private long timeoutDuration;
    }
}
