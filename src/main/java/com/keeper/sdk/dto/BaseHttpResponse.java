package com.keeper.sdk.dto;

import lombok.Data;

@Data
public class BaseHttpResponse<T> {

    private final T body;
    private final int statusCode;
    private final boolean isSuccess;
    private final Exception exception;

    // Constructors, Getters...
    public boolean is4xxClientError() {
        return statusCode >= 400 && statusCode < 500;
    }

    public boolean is5xxServerError() {
        return statusCode >= 500;
    }
}
