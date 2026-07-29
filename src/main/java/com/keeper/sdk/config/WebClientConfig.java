package com.keeper.sdk.config;

import com.keeper.sdk.config.properties.WebClientBatchTimeoutProperties;
import com.keeper.sdk.config.properties.WebClientPoolProperties;
import com.keeper.sdk.config.properties.WebClientTimeoutProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import static reactor.netty.http.HttpConnectionLiveness.log;

@Configuration
@RequiredArgsConstructor
public class WebClientConfig {

    private final Environment environment;


    @Bean
    public WebClientTimeoutProperties webClientTimeoutProperties() {
        return new WebClientTimeoutProperties();
    }

    @Bean
    public WebClientPoolProperties webClientPoolProperties() {
        return new WebClientPoolProperties();
    }

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .build();
    }

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean(name = "webClientSoapWebService")
    public WebClient webClientSoapWebService() {
        return WebClient.builder()
                .defaultHeader("Content-Type", "text/xml;charset=UTF-8")
                .defaultHeader("SOAPAction", "")
                .build();
    }

    @Bean(name = "webClientSoapWebServiceWithTimeout")
    public WebClient webClientSoapWebServiceWithTimeout(WebClient.Builder builder,
                                                        WebClientPoolProperties webClientPoolProperties,
                                                        WebClientTimeoutProperties webClientTimeoutProperties) {
        WebClientOptions webClientOptions = new WebClientOptions();
        HttpClient httpClient = webClientOptions.configHttpClient(webClientPoolProperties, webClientTimeoutProperties);
        return webClientOptions.webClientSoapServiceBuilder(builder, httpClient, environment).build();
    }

    @Bean(name = "webClientRestWebServiceWithTimeout")
    public WebClient webClientRestWebServiceWithTimeout(WebClient.Builder builder,
                                                        WebClientPoolProperties webClientPoolProperties,
                                                        WebClientTimeoutProperties webClientTimeoutProperties) {
        WebClientOptions webClientOptions = new WebClientOptions();
        HttpClient httpClient = webClientOptions.configHttpClient(webClientPoolProperties, webClientTimeoutProperties);
        return webClientOptions.webClientSoapServiceBuilder(builder, httpClient, environment).build();
    }

    @Bean(name = "webClientSoapWebServiceDEWithTimeout")
    public WebClient webClientSoapWebServiceWithTimeoutDE1(WebClient.Builder builder,
                                                           WebClientPoolProperties webClientPoolProperties,
                                                           WebClientBatchTimeoutProperties batchTimeoutProperties) {
        WebClientOptions webClientOptions = new WebClientOptions();
        HttpClient httpClient = webClientOptions.configHttpClient(webClientPoolProperties, batchTimeoutProperties);
        return webClientOptions.webClientSoapServiceBuilder(builder, httpClient, environment).filter(logRequestDuration()).build();
    }

    //*** Log Filter
    private ExchangeFilterFunction logRequestDuration() {
        return (request, next) -> {
            long startTime = System.currentTimeMillis();
            log.info(
                    "[HTTP Request] {} {} started",
                    request.method(),
                    request.url()
            );
            return next.exchange(request)
                    .doOnNext(response -> {
                        long durationMs = System.currentTimeMillis() - startTime;
                        log.info(
                                "[Http Response Time] status {} total {} ms",
                                response.statusCode(),
                                durationMs
                        );
                    })
                    .doOnError(error -> {
                        long durationMs =
                                System.currentTimeMillis() - startTime;
                        log.error(
                                "[Http Response Error] {} {} failed after {} ms",
                                request.method(),
                                request.url(),
                                durationMs,
                                error
                        );
                    });
        };
    }

}