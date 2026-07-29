package com.keeper.sdk.dto.xml;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarningDto {

    @JacksonXmlProperty(localName = "WCODE")
    private String warningCode;

    @JacksonXmlProperty(localName = "WDESC")
    private String warningDescription;
}
