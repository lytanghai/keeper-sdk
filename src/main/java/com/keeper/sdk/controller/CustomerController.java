package com.keeper.sdk.controller;

import com.keeper.sdk.dto.request.CreateCustomerRequest;
import com.keeper.sdk.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<Object> createCustomer(@RequestBody CreateCustomerRequest createCustomerRequest) {

        return new ResponseEntity<>(customerService.createCustomer(createCustomerRequest), HttpStatus.OK);
    }
}
