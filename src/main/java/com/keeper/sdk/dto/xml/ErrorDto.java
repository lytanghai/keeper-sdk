package com.keeper.sdk.dto.xml;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDto {

    @JacksonXmlProperty(localName = "ECODE")
    private String errorCode;

    @JacksonXmlProperty(localName = "EDESC")
    private String errorDescription;
}