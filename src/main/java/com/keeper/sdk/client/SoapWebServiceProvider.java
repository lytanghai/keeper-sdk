package com.keeper.sdk.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

@Slf4j
@Service
public class SoapWebServiceProvider {

    private final WebClient webClientSoapWebServiceWithTimeout;
    private final WebClient webClientSoapWebServiceWithoutTimeout;

    public SoapWebServiceProvider(@Qualifier("webClientSoapWebServiceWithTimeout") WebClient webClientSoapWebServiceWithTimeout,
                                  @Qualifier("webClientSoapWebServiceDEWithTimeout") WebClient webClientSoapWebServiceDEWithTimeout) {
        this.webClientSoapWebServiceWithTimeout = webClientSoapWebServiceWithTimeout;
        this.webClientSoapWebServiceWithoutTimeout =  webClientSoapWebServiceDEWithTimeout;
    }


    public Mono<String> sendSoapRequest(String xmlPayload, String endpointUri, int timeoutMillis) {
        log.debug("Sending SOAP request to endpoint: {}", endpointUri);

        return webClientSoapWebServiceWithTimeout.post()
                .uri(endpointUri)
                .bodyValue(xmlPayload)
                .retrieve()
                .bodyToMono(String.class)
                .timeout(Duration.ofMillis(timeoutMillis))
                .onErrorResume(TimeoutException.class, ex -> {
                    log.error("SOAP request timed out after {} ms", timeoutMillis, ex);
                    return Mono.error(new Exception(String.format("Flexcube service timeout %d ms", timeoutMillis)));
                });
    }

    public Mono<String> sendSoapRequestV2(String xmlPayload, String endpointUri, int timeoutMillis) {
        log.debug("Sending SOAP request to endpoint: {}", endpointUri);

        return webClientSoapWebServiceWithoutTimeout.post()
                .uri(endpointUri)
                .bodyValue(xmlPayload)
                .retrieve()
                .bodyToMono(String.class)
                .timeout(Duration.ofMillis(timeoutMillis))
                .onErrorResume(TimeoutException.class, ex -> {
                    log.error("SOAP request timed out after {} ms", timeoutMillis, ex);
                    return Mono.error(new Exception(String.format("Flexcube service timeout %d ms", timeoutMillis)));
                });
    }

}
