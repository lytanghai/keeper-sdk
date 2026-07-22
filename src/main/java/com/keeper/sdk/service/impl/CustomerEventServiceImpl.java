package com.keeper.sdk.service.impl;

import com.keeper.sdk.dto.request.CreateCustomerRequest;
import com.keeper.sdk.service.CustomerEventService;
import org.springframework.stereotype.Service;

@Service
public class CustomerEventServiceImpl implements CustomerEventService {

    @Override
    public void executor(CreateCustomerRequest request) {
        //operation start

        //update other logic...
    }
}
