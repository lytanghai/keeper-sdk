package com.keeper.sdk.service.handler;

import com.keeper.sdk.constant.ServiceConstant;
import com.keeper.sdk.dto.json.BaseDataResponseDto;
import com.keeper.sdk.dto.json.EmptyResponse;
import com.keeper.sdk.dto.json.FlexcubeErrorDto;
import com.keeper.sdk.dto.response.json.CustomerResponse;
import com.keeper.sdk.dto.response.xml.CustomerCreateEnvelopeDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;


@Slf4j
@Service
public class CustomerHandlerService {

    public FlexcubeErrorDto validateCustomerData(CustomerCreateEnvelopeDto customerCreateEnvelopeDto) {
        FlexcubeErrorDto flexcubeErrorDto = new FlexcubeErrorDto();

        if (customerCreateEnvelopeDto == null ||
                customerCreateEnvelopeDto.getBody() == null ||
                customerCreateEnvelopeDto.getBody().getCreateCustomerResponse() == null) {
            log.warn("CustomerEnvelope is null or empty");
            flexcubeErrorDto.getErrors().put(ServiceConstant.FC_TXN_FAILURE, "Customer response is null or empty");
            return flexcubeErrorDto;
        }

        var customerHeader = customerCreateEnvelopeDto.getBody().getCreateCustomerResponse().getFcubsHeader();
        var customerBody = customerCreateEnvelopeDto.getBody().getCreateCustomerResponse().getFcubsBody();

        if (customerHeader == null) {
            log.warn("CustomerHeader is null or empty");
            flexcubeErrorDto.getErrors().put(ServiceConstant.FC_TXN_FAILURE, "Customer header response is null or empty");
            return flexcubeErrorDto;
        }

        if (customerBody == null) {
            log.warn("CustomerDetails is null or empty");
            flexcubeErrorDto.getErrors().put(ServiceConstant.FC_TXN_FAILURE, "Customer detail response is null or empty");
            return flexcubeErrorDto;
        }

        if (ServiceConstant.TXN_SUCCESS.equals(customerHeader.getMsgStat())) {
            flexcubeErrorDto.getErrors().put(ServiceConstant.TXN_SUCCESS, ServiceConstant.TXN_SUCCESS);
            return flexcubeErrorDto;
        }

        log.warn("Customer failed with response code: {}", customerHeader.getMsgStat());
        if (ServiceConstant.FC_TXN_FAILURE.equalsIgnoreCase(customerHeader.getMsgStat())) {
            var errorResponse = customerCreateEnvelopeDto.getBody().getCreateCustomerResponse().getFcubsBody();
            if (errorResponse != null) {
                if (errorResponse.getErrors().isEmpty()) {
                    log.error("Customer failed but no error details provided.");
                    flexcubeErrorDto.getErrors().put(ServiceConstant.FC_TXN_FAILURE, "Customer failed but no error details provided.");
                } else {
                    errorResponse.getErrors().forEach(errorDetail ->
                            flexcubeErrorDto.getErrors().put(errorDetail.getErrorCode(), errorDetail.getErrorDescription()));
                }
                return flexcubeErrorDto;
            }
        }

        log.error("Customer failed with unknown error.");
        flexcubeErrorDto.getErrors().put(ServiceConstant.FC_TXN_UNKNOW_ERROR, "Customer failed with unknown error.");
        return flexcubeErrorDto;
    }


    public BaseDataResponseDto constructCustomerFailureResponse(FlexcubeErrorDto flexcubeErrorDto) {
        return new BaseDataResponseDto(
                flexcubeErrorDto.getFirstKey(),
                flexcubeErrorDto.getFirstKey(),
                flexcubeErrorDto.getFirstValue(),
                flexcubeErrorDto.concatenateErrors(),
                new EmptyResponse()
        );
    }

    public BaseDataResponseDto constructCustomerSuccessResponse(CustomerResponse createCustomerResponse) {
        return new BaseDataResponseDto(
                ServiceConstant.TXN_SUCCESS,
                ServiceConstant.FC_TXN_SUCCESS_CODE,
                ServiceConstant.CREATED_SUCCESS,
                ServiceConstant.CREATED_SUCCESS,
                createCustomerResponse
        );
    }

    public BaseDataResponseDto constructGeneralSuccessResponse(Object response, String message) {
        return new BaseDataResponseDto(
                ServiceConstant.TXN_SUCCESS,
                ServiceConstant.FC_TXN_SUCCESS_CODE,
                message,
                message,
                response
        );
    }

    public Mono<BaseDataResponseDto> constructCustomerSuccessResponse(EmptyResponse emptyResponse, String message) {
        return Mono.just(new BaseDataResponseDto(
                ServiceConstant.TXN_SUCCESS,
                ServiceConstant.FC_TXN_SUCCESS_CODE,
                message,
                message,
                emptyResponse
        ));
    }

    public Mono<BaseDataResponseDto> constructCustomerSuccessResponse(Object response, String message) {
        return Mono.just(new BaseDataResponseDto(
                ServiceConstant.TXN_SUCCESS,
                ServiceConstant.FC_TXN_SUCCESS_CODE,
                message,
                message,
                response
        ));
    }

    public Mono<BaseDataResponseDto> constructCustomerFailResponse(EmptyResponse emptyResponse, String errorCode,
                                                                   String message) {
        return Mono.just(new BaseDataResponseDto(
                ServiceConstant.FC_TXN_FAILURE,
                errorCode,
                message,
                message,
                emptyResponse
        ));
    }


    public BaseDataResponseDto constructDynamicSuccessResponse(Object response, String code, String message) {
        return new BaseDataResponseDto(
                ServiceConstant.TXN_SUCCESS,
                ServiceConstant.FC_TXN_SUCCESS_CODE,
                message,
                message,
                response
        );
    }

}