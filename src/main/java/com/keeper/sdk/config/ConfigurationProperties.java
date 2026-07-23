package com.keeper.sdk.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
public class ConfigurationProperties {

    @Value("${oracle.datasource.username:}")
    private String oracleUsername;

    @Value("${oracle.datasource.password:}")
    private String oraclePassword;

    @Value("${serverside.datasource.username:}")
    private String serverSideUsername;

    @Value("${serverside.datasource.password:}")
    private String serverSidePassword;

}
