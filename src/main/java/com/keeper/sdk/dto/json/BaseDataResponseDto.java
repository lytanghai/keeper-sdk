package com.keeper.sdk.dto.json;

import com.fasterxml.jackson.annotation.JsonProperty;

public record BaseDataResponseDto(
        @JsonProperty("code") String code,
        @JsonProperty("error_code") String errorCode,
        @JsonProperty("message") String message,
        @JsonProperty("error_message") String errorMessage,
        @JsonProperty("data") Object data
) {

}
