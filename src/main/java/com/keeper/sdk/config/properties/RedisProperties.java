package com.keeper.sdk.config.properties;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ToString
@Getter
@Setter
@ConfigurationProperties(prefix = "spring.data.redis")
public class RedisProperties {

    private String host;

    private int port;

    private String password;

    private String sentinelMaster;

    private String sentinelNodes;

    private boolean enabledSSL = false;

    private boolean enabledVault = true;

    private boolean enabledRedisPassword = true;

    private String messageResponseKey;
}
