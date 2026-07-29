package com.keeper.sdk.config;

import com.keeper.sdk.config.properties.WebClientBatchTimeoutProperties;
import com.keeper.sdk.config.properties.WebClientPoolProperties;
import com.keeper.sdk.config.properties.WebClientTimeoutProperties;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.core.env.Environment;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;

import javax.net.ssl.SSLException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static io.netty.channel.ChannelOption.CONNECT_TIMEOUT_MILLIS;

public class WebClientOptions {

    public WebClient.Builder webClientIgnoreSslBase(
            WebClient.Builder builder,
            WebClientPoolProperties poolProps,
            Environment environment
    ) throws SSLException {
        SslContext sslContext = SslContextBuilder.forClient().trustManager(InsecureTrustManagerFactory.INSTANCE).build();
        HttpClient httpClient = HttpClient.create(configConnectionPool(poolProps)).secure(t -> t.sslContext(sslContext));
        return webClientBuilder(builder, httpClient, environment);
    }

    public ConnectionProvider configConnectionPool(WebClientPoolProperties poolingProps) {
        return ConnectionProvider
                .builder(poolingProps.getName())
                .maxConnections(poolingProps.getMaxConnections())
                .maxIdleTime(poolingProps.getMaxIdleTime())
                .maxLifeTime(poolingProps.getMaxLifeTime())
                .pendingAcquireTimeout(poolingProps.getPendingAcquireTimeout())
                .evictInBackground(poolingProps.getEvictInBackground())
                .build();
    }

    public HttpClient configHttpClient(WebClientPoolProperties poolingProps, WebClientTimeoutProperties timeoutProps) {
        HttpClient httpClient = poolingProps != null ? HttpClient.create(configConnectionPool(poolingProps)) : HttpClient.create();
        return httpClient
                .option(CONNECT_TIMEOUT_MILLIS, timeoutProps.getConnectTimeoutMillis())
                .responseTimeout(Duration.ofMillis(timeoutProps.getResponseTimeoutMillis()))
                .doOnConnected(conn -> conn
                        .addHandlerLast(new ReadTimeoutHandler(timeoutProps.getReadTimeoutSocketMillis(), TimeUnit.MILLISECONDS))
                        .addHandlerLast(new WriteTimeoutHandler(timeoutProps.getWriteTimeoutSocketMillis(), TimeUnit.MILLISECONDS)));
    }

    public HttpClient configHttpClient(WebClientPoolProperties poolingProps, WebClientBatchTimeoutProperties timeoutProps) {
        HttpClient httpClient = poolingProps != null ? HttpClient.create(configConnectionPool(poolingProps)) : HttpClient.create();

        int respTimeout = timeoutProps.getResponseTimeoutBatch();

        return httpClient
                .option(CONNECT_TIMEOUT_MILLIS, timeoutProps.getConnectTimeoutMillis())
                .responseTimeout(Duration.ofMillis(respTimeout))
                .doOnConnected(conn -> conn
                        .addHandlerLast(new ReadTimeoutHandler(timeoutProps.getReadTimeoutSocketMillis(), TimeUnit.MILLISECONDS))
                        .addHandlerLast(new WriteTimeoutHandler(timeoutProps.getWriteTimeoutSocketMillis(), TimeUnit.MILLISECONDS)));
    }

    public HttpClient configHttpClient(WebClientTimeoutProperties timeoutProps) {
        return HttpClient
                .create()
                .option(CONNECT_TIMEOUT_MILLIS, timeoutProps.getConnectTimeoutMillis())
                .responseTimeout(Duration.ofMillis(timeoutProps.getResponseTimeoutMillis()))
                .doOnConnected(conn -> conn
                        .addHandlerLast(new ReadTimeoutHandler(timeoutProps.getReadTimeoutSocketMillis(), TimeUnit.MILLISECONDS))
                        .addHandlerLast(new WriteTimeoutHandler(timeoutProps.getWriteTimeoutSocketMillis(), TimeUnit.MILLISECONDS)));
    }

    public HttpClient configHttpClient(WebClientPoolProperties poolingProps, WebClientTimeoutProperties timeoutProps, String reqType) {
        HttpClient httpClient = poolingProps != null ? HttpClient.create(configConnectionPool(poolingProps)) : HttpClient.create();

        int respTimeout = timeoutProps.getResponseTimeoutMillis();
        return httpClient
                .option(CONNECT_TIMEOUT_MILLIS, timeoutProps.getConnectTimeoutMillis())
                .responseTimeout(Duration.ofMillis(respTimeout))
                .doOnConnected(conn -> conn
                        .addHandlerLast(new ReadTimeoutHandler(timeoutProps.getReadTimeoutSocketMillis(), TimeUnit.MILLISECONDS))
                        .addHandlerLast(new WriteTimeoutHandler(timeoutProps.getWriteTimeoutSocketMillis(), TimeUnit.MILLISECONDS)));
    }

    public WebClient.Builder webClientBuilder(
            WebClient.Builder builder,
            HttpClient httpClient,
            Environment environment
    ) {
        WebClient.Builder clientBuilder = builder.clientConnector(new ReactorClientHttpConnector(httpClient));
        return clientBuilder.defaultHeader("SERVICE-NAME", environment.getProperty("spring.application.name"));
    }

    public WebClient.Builder webClientSoapServiceBuilder(
            WebClient.Builder builder,
            HttpClient httpClient,
            Environment environment
    ) {
        WebClient.Builder clientBuilder = builder.clientConnector(new ReactorClientHttpConnector(httpClient));
        return clientBuilder
                .defaultHeader("SERVICE-NAME", environment.getProperty("spring.application.name"))
                .defaultHeader("Content-Type", "text/xml;charset=UTF-8")
                .defaultHeader("SOAPAction", "");

    }

}
