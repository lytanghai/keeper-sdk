package com.keeper.sdk.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
public class ConfigProperties {

    @Value("${redis.datasource.password:}")
    private String redisPassword;

}
