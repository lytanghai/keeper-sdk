package com.keeper.sdk.service;

import com.keeper.sdk.dto.response.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final RedisTemplate<String, CustomerResponse> customerRedisTemplate;

    private void getCustomer(String customerId){
        CustomerResponse response = null;
        HashOperations<String, String, CustomerResponse> hashOperations =
                customerRedisTemplate.opsForHash();
        response = hashOperations.get("aml-screening-customer", customerId);
    }

}
