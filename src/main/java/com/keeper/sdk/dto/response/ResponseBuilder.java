package com.keeper.sdk.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ResponseBuilder<R>(
        @JsonProperty("code") String code,
        @JsonProperty("error_code") String errorCode,
        @JsonProperty("message") String message,
        @JsonProperty("error_message") String errorMessage,
        @JsonProperty("data") Object data) {
}
