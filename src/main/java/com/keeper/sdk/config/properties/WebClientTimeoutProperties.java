package com.keeper.sdk.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Setter
@Getter
@ConfigurationProperties(prefix = "webclient.timeout")
public class WebClientTimeoutProperties {

    /**
     * This is the maximum time to establish a connection to the remote server.
     */
    private int connectTimeoutMillis = 1000 * 30;

    /**
     * Applies to the entire request-response exchange once the connection is established.
     */
    private int responseTimeoutMillis = 1000 * 60 * 2;

    /**
     * This is the maximum time to wait for a response after the connection is established at the socket level.
     */
    private int readTimeoutSocketMillis = 10 * 6000;

    /**
     * This is the maximum time to wait for sending data to the server at the socket level.
     */
    private int writeTimeoutSocketMillis = 10 * 6000;

    private int responseTimeoutBatch = responseTimeoutMillis;
}
