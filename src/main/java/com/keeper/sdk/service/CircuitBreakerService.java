package com.keeper.sdk.service;

import com.keeper.sdk.config.properties.ResilienceProperties;
import com.keeper.sdk.dto.request.CircuitBreakerRequest;
import com.keeper.sdk.dto.response.CircuitBreakerResponse;
import com.keeper.sdk.util.DateUtils;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class CircuitBreakerService {

    private final CircuitBreakerRegistry circuitBreakerRegistry;
    private final ResilienceProperties resilienceProperties;
    private final Map<String, Instant> stateTransitionMap = new ConcurrentHashMap<>();

    @PostConstruct
    public void registerListeners() {
        circuitBreakerRegistry.getAllCircuitBreakers()
                .forEach(cb ->
                        cb.getEventPublisher()
                                .onStateTransition(
                                        e -> stateTransitionMap.put(cb.getName(), Instant.now())
                                )
                );
    }

    public Mono<CircuitBreakerResponse> listCircuitBreaker() {
        return Mono.fromSupplier(this::listCircuitBreakers);
    }

    public Mono<String> updateState(CircuitBreakerRequest request) throws Exception {
        String newState = request.getNewState().toUpperCase();

        if (request.getApplyAll()) {
            return Mono.fromSupplier(this::listCircuitBreakers)
                    .doOnNext(info -> info.getCircuitBreakerInstances().forEach(instance -> {
                        CircuitBreaker cb = circuitBreakerRegistry.circuitBreaker(instance.getName());
                        switch (newState) {
                            case "OPEN" -> cb.transitionToOpenState();
                            case "CLOSED" -> cb.transitionToClosedState();
                            case "HALF_OPEN" -> cb.transitionToHalfOpenState();
                            default -> {
                                try {
                                    throw new Exception(
                                            "Invalid state: " + newState + " ONLY: [CLOSED, OPEN, HALF_OPEN]");
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }))
                    .then(Mono.just(newState));
        } else {
            CircuitBreaker cb = circuitBreakerRegistry.circuitBreaker(request.getBreakerName());
            switch (newState) {
                case "OPEN" -> cb.transitionToOpenState();
                case "CLOSED" -> cb.transitionToClosedState();
                case "HALF_OPEN" -> cb.transitionToHalfOpenState();
                default -> throw new Exception(
                        "Invalid state: " + newState + " ONLY: [CLOSED, OPEN, HALF_OPEN]");
            }
            return Mono.just(newState);
        }
    }

    public Mono<String> enableBreaker(CircuitBreakerRequest request) {
        String option = request.getOption().toUpperCase();

        if (request.getApplyAll()) {
            return Mono.fromSupplier(this::listCircuitBreakers)
                    .doOnNext(info -> info.getCircuitBreakerInstances().forEach(instance -> {
                        CircuitBreaker cb = circuitBreakerRegistry.circuitBreaker(instance.getName());
                        if ("ON".equals(option)) {
                            cb.transitionToClosedState();
                        } else {
                            cb.transitionToDisabledState();
                        }
                    }))
                    .then(Mono.just(option));
        } else {
            CircuitBreaker cb = circuitBreakerRegistry.circuitBreaker(request.getBreakerName());
            if ("ON".equals(option)) {
                cb.transitionToClosedState();
            } else {
                cb.transitionToDisabledState();
            }
            return Mono.just(option);
        }
    }

    private CircuitBreakerResponse listCircuitBreakers() {
        List<CircuitBreakerResponse.CircuitBreakerInstance> instances = circuitBreakerRegistry
                .getAllCircuitBreakers()
                .stream()
                .map(cb -> CircuitBreakerResponse.CircuitBreakerInstance.builder()
                        .name(cb.getName())
                        .state(cb.getState().name())
                        .lastStateTransition(DateUtils.formatInstant(
                                stateTransitionMap.getOrDefault(cb.getName(), Instant.now())))
                        .build())
                .toList();

        return CircuitBreakerResponse.builder()
                .enabled(resilienceProperties.getEnabled())
                .circuitBreakerInstances(instances)
                .build();
    }

}
