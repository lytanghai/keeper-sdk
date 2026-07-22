package com.keeper.sdk.service;

import com.keeper.sdk.dto.request.CreateCustomerRequest;

public interface CustomerEventService {
    void executor(CreateCustomerRequest request);
}
