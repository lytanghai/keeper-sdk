package com.keeper.sdk.service;

import com.keeper.sdk.config.properties.ResilienceProperties;
import com.keeper.sdk.config.properties.ServiceProperties;
import com.keeper.sdk.dto.request.EventRequest;
import com.keeper.sdk.dto.request.TransactionRequest;
import com.keeper.sdk.dto.response.ResponseBuilder;
import com.keeper.sdk.http.RestWebServiceProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

@Service
@Slf4j
@RequiredArgsConstructor
public class EventService {

    private final RestWebServiceProvider webClientHttp;
    private final ServiceProperties mlopsProperties;
    private final ResilienceProperties resilienceProperties;

    private final Object lock = new Object();

    private final List<String> TRANSACTION_EVENTS = List.of("TRANSACTION","DIGITAL_LOAN");
    private final List<String> ACCOUNT_OPENING_EVENTS = List.of("FIX_TD");
    private final List<String> DIGITAL_LOAN_EVENTS = List.of("SAVING_FOR_GOAL");

    public Mono<ResponseBuilder> JibJibMissionEventTrigger(EventRequest jibJibEventRequest) {
        String circuitBreakerName = null;
        String event = jibJibEventRequest.getEvent();

        if(resilienceProperties.getEnabled() && mlopsProperties.isEnableCircuit()) {
            if (mlopsProperties.isApplyDefault()) {
                circuitBreakerName = "default";
            } else if(TRANSACTION_EVENTS.contains(event)){
                circuitBreakerName = "transaction";
            } else if(ACCOUNT_OPENING_EVENTS.contains(event)){
                circuitBreakerName = "account-update";
            } else if (DIGITAL_LOAN_EVENTS.contains(event)){
                circuitBreakerName = "digital-loan";
            }
        } else {
            log.info(">>>circuit breaker not enabled");
        }

        Object requestBody;

        if("transaction".equals(event)) {
            requestBody = transactionRequest(jibJibEventRequest);
        } else {
            log.info("event not supported");
            return Mono.just(null);
        }

        return webClientHttp.sendPostRequestWithRetry(
                        mlopsProperties.getBaseUrl() + mlopsProperties.getTxnEvent(),
                        mlopsProperties.getTimeout(),
                        requestBody,
                        circuitBreakerName, // null == circuit disable
                        null,
                        mlopsProperties.getMaxRetries(),
                        mlopsProperties.getRetryDelay(),
                        String.class)
                .map(r -> {
                    if("ok".equalsIgnoreCase(r.data().toString())){
                        log.info(">>> event {} customerNo {} has been sent successfully",
                                event, jibJibEventRequest.getPayload().getSender().getCustomerNo());
                    }
                    return buildSuccessResponse(r.data());
                });
    }

    public static <T> ResponseBuilder<T> buildSuccessResponse(T data) {
        if (data instanceof ResponseBuilder) {
            return (ResponseBuilder<T>) data;
        }
        return new ResponseBuilder<>(
                "SUCCESS_200",
                null,
                "SUCCESS",
                null,
                data
        );
    }

    private <T, P> T mapEvent(
            EventRequest request,
            Supplier<T> eventSupplier,
            Function<EventRequest.Payload, P> payloadMapper,
            BiConsumer<T, P> payloadSetter) {

        if (request.getPayload() == null) {
            log.error("payload is null");
            return null;
        }

        T event = eventSupplier.get();
         if (event instanceof TransactionRequest) {
            ((TransactionRequest) event).setChannel(request.getChannel());
            ((TransactionRequest) event).setEvent(request.getEvent());
        }

        P payload = payloadMapper.apply(request.getPayload());
        payloadSetter.accept(event, payload);

        return event;
    }

    private TransactionRequest transactionRequest(EventRequest request) {
        return mapEvent(
                request,
                TransactionRequest::new,
                payload -> {
                    TransactionRequest.Payload p = new TransactionRequest.Payload();
                    p.setMasterAccountId(payload.getMasterAccountId());

                    if (payload.getSender() != null) {
                        TransactionRequest.UserType sender = new TransactionRequest.UserType();
                        sender.setAccountNo(payload.getSender().getAccountNo());
                        sender.setCustomerNo(payload.getSender().getCustomerNo());
                        sender.setAccountDesc(payload.getSender().getAccountDesc());
                        p.setSender(sender);
                    }

                    if (payload.getReceiver() != null) {
                        TransactionRequest.UserType receiver = new TransactionRequest.UserType();
                        receiver.setAccountNo(payload.getReceiver().getAccountNo());
                        receiver.setCustomerNo(payload.getReceiver().getCustomerNo());
                        receiver.setAccountDesc(payload.getReceiver().getAccountDesc());
                        p.setReceiver(receiver);
                    }

                    p.setTransactionId(payload.getTransactionId());
                    p.setTransactionRef(payload.getTransactionRef());
                    p.setTransactionDate(payload.getTransactionDate());
                    p.setAmount(payload.getAmount());
                    p.setCurrency(payload.getCurrency());
                    p.setServiceType(payload.getServiceType());
                    p.setServiceSubType(payload.getServiceSubType());
                    p.setBranchCode(payload.getBranchCode());
                    p.setLatitude(payload.getLatitude());
                    p.setLongitude(payload.getLongitude());
                    p.setPhoneNumber(payload.getPhoneNumber());
                    p.setAdditionalInfo(
                            payload.getAdditionalInfo() == null
                                    ? new HashMap<>()
                                    : payload.getAdditionalInfo()
                    );

                    return p;
                },
                TransactionRequest::setPayload
        );
    }
}
