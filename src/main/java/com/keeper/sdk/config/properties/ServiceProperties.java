package com.keeper.sdk.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "service")
public class ServiceProperties {
    private boolean enableCircuit;
    private boolean applyDefault;
    private String baseUrl;
    private String txnEvent;
    private Integer timeout = 30000;
    private Integer retryDelay = 30000;
    private Integer maxRetries = 3;
    private Integer tokenExpire = 2700; //2700 * 1000L 45 min
}
