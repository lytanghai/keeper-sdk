package com.keeper.sdk.event.model;

import com.keeper.sdk.dto.response.MockBaseCreateCustomerResponse;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Setter
@Getter
public class CustomerEvent extends ApplicationEvent {

    //Response DTOs
    MockBaseCreateCustomerResponse createCustomerResponse;

    public CustomerEvent(Object source) {
        super(source);
    }
}
