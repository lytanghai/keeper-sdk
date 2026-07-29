package com.keeper.sdk.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CircuitBreakerResponse {

    private boolean enabled;

    private List<CircuitBreakerInstance> circuitBreakerInstances;

    @Data
    @Builder
    public static class CircuitBreakerInstance {
        private String name;

        private String state;

        @JsonProperty("last_state_transition")
        private String lastStateTransition;
    }
}
