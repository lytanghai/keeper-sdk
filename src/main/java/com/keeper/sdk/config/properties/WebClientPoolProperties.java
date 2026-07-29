package com.keeper.sdk.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@Setter
@Getter
@ConfigurationProperties(prefix = "webclient.pool")
public class WebClientPoolProperties {

    /**
     * The name is used to identify and track the connection pool. It's helpful for debugging or logging purposes when managing multiple pools
     */
    private String name = "flexcube-connection-pool";

    /**
     * Sets the maximum number of connections the pool will manage concurrently
     */
    private int maxConnections = 500;

    /**
     * Sets the maximum duration a connection can remain idle in the pool before being evicted
     */
    private Duration maxIdleTime = Duration.ofSeconds(15);

    /**
     * Sets the maximum lifetime of a connection in the pool, regardless of its usage
     */
    private Duration maxLifeTime = Duration.ofSeconds(60);

    /**
     * Specifies the maximum amount of time to wait for a connection to become available when all are in use
     */
    private Duration pendingAcquireTimeout = Duration.ofSeconds(60);

    /**
     * Configures the interval at which background eviction tasks will run to clean up idle or expired connections
     */
    private Duration evictInBackground = Duration.ofSeconds(60);
}
