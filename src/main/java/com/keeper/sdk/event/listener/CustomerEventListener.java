package com.keeper.sdk.event.listener;

import com.keeper.sdk.dto.request.CreateCustomerRequest;
import com.keeper.sdk.dto.response.CreateCustomerResponse;
import com.keeper.sdk.dto.response.MockBaseCreateCustomerResponse;
import com.keeper.sdk.event.model.CustomerEvent;
import com.keeper.sdk.service.CustomerEventService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.concurrent.Executor;

@Component
@Slf4j
public class CustomerEventListener implements ApplicationListener<CustomerEvent> {

    private final Executor executor;
    private final CustomerEventService customerEventService;

    public CustomerEventListener(@Qualifier("taskExecutor") Executor executor,
                                 CustomerEventService customerEventService) {
        this.executor = executor;
        this.customerEventService = customerEventService;
    }
    @Override
    public void onApplicationEvent(CustomerEvent event) {
        var response = this.createCustomer(null);

        MockBaseCreateCustomerResponse responseMapper = new  MockBaseCreateCustomerResponse();
        responseMapper.setCustomerAccount(response);

        event.setCreateCustomerResponse(responseMapper);
    }

    private CreateCustomerResponse createCustomer(CreateCustomerRequest request) {
        //operation start

        //biz logic
        customerEventService.executor(request);

        //mock response
        CreateCustomerResponse response = new CreateCustomerResponse();
        response.setFullName("TANGHAI LY");
        response.setCreatedAt(new Date().toString());

        return response;
    }


}
