package com.keeper.sdk.controller;

import com.keeper.sdk.dto.request.CircuitBreakerRequest;
import com.keeper.sdk.dto.response.CircuitBreakerResponse;
import com.keeper.sdk.service.CircuitBreakerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/circuit-breakers")
@RequiredArgsConstructor
public class CircuitBreakerController {

    private final CircuitBreakerService circuitBreakerService;

    @GetMapping
    public ResponseEntity<Mono<CircuitBreakerResponse>> listCircuitBreakers() {
        return new ResponseEntity<>(circuitBreakerService.listCircuitBreaker(), HttpStatus.OK);
    }

    /**
     * state: CLOSED, OPEN, HALF-OPEN
     **/
    @PostMapping("/update/state")
    public ResponseEntity<Mono<String>> updateState(@RequestBody CircuitBreakerRequest circuitBreakerRequest) throws Exception {
        return new ResponseEntity<>(circuitBreakerService.updateState(circuitBreakerRequest), HttpStatus.OK);
    }

    /**
     * option: ON / OFF
     **/
    @PostMapping("enable/state")
    public ResponseEntity<Mono<String>> switchCircuitBreakerState(@RequestBody CircuitBreakerRequest circuitBreakerRequest) {
        return new ResponseEntity<>(circuitBreakerService.enableBreaker(circuitBreakerRequest), HttpStatus.OK);
    }
}
