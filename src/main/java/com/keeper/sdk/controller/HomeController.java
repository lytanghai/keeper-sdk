package com.keeper.sdk.controller;

import com.keeper.sdk.utils.RestClientHttpUtils;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class HomeController {

    private final RestClientHttpUtils restClientHttpUtils;

    public void test() {
        restClientHttpUtils.post("customer-connector", "", null, String.class);
    }

}
