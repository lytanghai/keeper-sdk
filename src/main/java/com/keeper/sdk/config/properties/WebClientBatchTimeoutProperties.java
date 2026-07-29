package com.keeper.sdk.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service
@Setter
@Getter
@ConfigurationProperties(prefix = "webclient.batch.timeout")
public class WebClientBatchTimeoutProperties {

    /**
     * This is the maximum time to establish a connection to the remote server.
     */
    private int connectTimeoutMillis = 1000 * 5;

    private int connectTimeoutMillisCP = 1000 * 5;

    /**
     * Applies to the entire request-response exchange once the connection is established.
     */
    private int responseTimeoutMillis = 180000;

    /**
     * This is the maximum time to wait for a response after the connection is established at the socket level.
     */
    private int readTimeoutSocketMillis = 180000;

    /**
     * This is the maximum time to wait for sending data to the server at the socket level.
     */
    private int writeTimeoutSocketMillis = 180000;

    private int responseTimeoutBatch = responseTimeoutMillis;

}
