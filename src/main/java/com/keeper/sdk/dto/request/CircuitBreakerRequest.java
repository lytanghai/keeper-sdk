package com.keeper.sdk.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CircuitBreakerRequest {
    @JsonProperty("breaker_name")
    private String breakerName;

    @JsonProperty("new_state")
    private String newState;

    private String option;

    @JsonProperty("apply_all")
    private Boolean applyAll = false;
}
