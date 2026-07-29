package com.keeper.sdk.dto.response.xml;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import com.keeper.sdk.constant.ServiceConstant;
import com.keeper.sdk.dto.xml.ErrorDto;
import com.keeper.sdk.dto.xml.HeaderDto;
import com.keeper.sdk.dto.xml.WarningDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@JacksonXmlRootElement(localName = "Envelope", namespace = ServiceConstant.FC_NAMESPACE_ENVELOPE)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerCreateEnvelopeDto {


    @JacksonXmlProperty(localName = "Body", namespace = ServiceConstant.FC_NAMESPACE_ENVELOPE)
    private BodyDto body;

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class BodyDto {
        @JacksonXmlProperty(localName = "CREATECUSTOMER_FSFS_RES", namespace = ServiceConstant.FC_NAMESPACE_FCUBS_CUSTOMER_SERVICE)
        private CreateCustomerResponse createCustomerResponse;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CreateCustomerResponse {

        @JacksonXmlProperty(localName = "FCUBS_HEADER")
        private HeaderDto fcubsHeader;

        @JacksonXmlProperty(localName = "FCUBS_BODY")
        private BodyDataDto fcubsBody;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class BodyDataDto {

        @JacksonXmlProperty(localName = "Customer-Full")
        private FcCustomerBasedDto.CustomerFullDto customerFullDto;

        @JacksonXmlElementWrapper(localName = "FCUBS_ERROR_RESP")
        @JacksonXmlProperty(localName = "ERROR")
        private List<ErrorDto> errors;

        @JacksonXmlElementWrapper(localName = "FCUBS_WARNING_RESP")
        @JacksonXmlProperty(localName = "WARNING")
        private List<WarningDto> warnings;
    }


}