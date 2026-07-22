package com.keeper.sdk.service;

import com.keeper.sdk.dto.request.CreateCustomerRequest;
import com.keeper.sdk.dto.response.CreateCustomerResponse;
import com.keeper.sdk.dto.response.MockBaseCreateCustomerResponse;
import com.keeper.sdk.event.model.CustomerEvent;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
public class CustomerService {

    private ApplicationEventPublisher publisher;

    public MockBaseCreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest) {
        CustomerEvent createCustomerEvent = new  CustomerEvent(createCustomerRequest);
        publisher.publishEvent(createCustomerEvent);

        MockBaseCreateCustomerResponse response = createCustomerEvent.getCreateCustomerResponse();
        if(response == null)
            log.info("failed to create customer");

        return response;
    }

}
