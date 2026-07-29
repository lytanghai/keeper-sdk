package com.keeper.sdk.service;

import com.keeper.sdk.client.SoapWebServiceProvider;
import com.keeper.sdk.constant.ServiceConstant;
import com.keeper.sdk.dto.json.BaseDataResponseDto;
import com.keeper.sdk.dto.json.FlexcubeErrorDto;
import com.keeper.sdk.dto.request.CustomerCreateRequest;
import com.keeper.sdk.dto.response.json.CustomerResponse;
import com.keeper.sdk.dto.response.xml.CustomerCreateEnvelopeDto;
import com.keeper.sdk.mapper.CustomerResponseMapper;
import com.keeper.sdk.service.handler.CustomerHandlerService;
import com.keeper.sdk.service.handler.CustomerXmlPayloadHandlerService;
import com.keeper.sdk.util.DataConverterUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@AllArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerXmlPayloadHandlerService customerXmlPayloadHandlerService;
    private final CustomerHandlerService customerHandlerService;
    private final SoapWebServiceProvider soapWebServiceProvider;
    private final CustomerResponseMapper customerResponseMapper;

    public Mono<BaseDataResponseDto> createCustomerNumber(CustomerCreateRequest customerCreateRequest) {
        String xmlPayload = customerXmlPayloadHandlerService.createCustomerNumberXmlPayload(customerCreateRequest,"createCustomer");
        if (xmlPayload == null) {
            log.error("Failed to generate XML payload for create customer request");
            return Mono.error(new Exception("Failed to generate XML payload for create customer request"));
        }
        return processingCreateCustomerNumberResponse(xmlPayload, "Failed to create customer");
    }

    public Mono<BaseDataResponseDto> processingCreateCustomerNumberResponse(String xmlPayload, String message) {
        return postingToFlexcubeCustomerService(xmlPayload)
                .flatMap(customerXmlResponse -> {
                    if (customerXmlResponse == null) {
                        return Mono.error(new Exception(message));
                    }

                    CustomerCreateEnvelopeDto customerCreateEnvelopeDto = DataConverterUtils.convertXmlContentToDto(customerXmlResponse, CustomerCreateEnvelopeDto.class);
                    FlexcubeErrorDto flexcubeErrorDto = customerHandlerService.validateCustomerData(customerCreateEnvelopeDto);

                    BaseDataResponseDto baseDataResponseDto;
                    if (ServiceConstant.TXN_SUCCESS.equals(flexcubeErrorDto.getErrors().get(ServiceConstant.TXN_SUCCESS))) {
                        CustomerCreateEnvelopeDto.BodyDataDto bodyDataDto = customerCreateEnvelopeDto.getBody().getCreateCustomerResponse().getFcubsBody();

                        CustomerResponse.CustomerPersonalData customerPersonalData = customerResponseMapper.mapCustomerPersonal(
                                bodyDataDto.getCustomerFullDto().getCustomerPersonal());
                        CustomerResponse customerResponse = customerResponseMapper.toCoreCreateCustomerResponse(bodyDataDto.getCustomerFullDto());
                        customerResponse.setCustomerPersonalData(customerPersonalData);

                        baseDataResponseDto = customerHandlerService.constructCustomerSuccessResponse(customerResponse);
                    } else {
                        baseDataResponseDto = customerHandlerService.constructCustomerFailureResponse(flexcubeErrorDto);
                    }

                    log.info("Customer preparing response out: {}", baseDataResponseDto);
                    return Mono.just(baseDataResponseDto);
                });
    }

    public Mono<String> postingToFlexcubeCustomerService(String xmlPayload) {
        log.info("Customer service request XML payload: {}", xmlPayload);
        return soapWebServiceProvider.sendSoapRequest(xmlPayload,
                        "http://10.xx.1xx.13:x0x2/xx/xxx",
                        45000)
                .doOnSuccess(response -> log.debug("Customer service response: {}", DataConverterUtils.prettyXml(response)))
                .doOnError(error -> log.error("Customer service error message: {}", error.getMessage()));
    }
}
