package com.keeper.sdk.dto.xml;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class HeaderDto {
    @JacksonXmlProperty(localName = "SOURCE")
    private String source;

    @JacksonXmlProperty(localName = "UBSCOMP")
    private String ubsComp;

    @JacksonXmlProperty(localName = "MSGID")
    private String msgId;

    @JacksonXmlProperty(localName = "CORRELID")
    private String correlId;

    @JacksonXmlProperty(localName = "USERID")
    private String userId;

    @JacksonXmlProperty(localName = "ENTITY")
    private String entity;

    @JacksonXmlProperty(localName = "BRANCH")
    private String branch;

    @JacksonXmlProperty(localName = "MODULEID")
    private String moduleId;

    @JacksonXmlProperty(localName = "SERVICE")
    private String service;

    @JacksonXmlProperty(localName = "OPERATION")
    private String operation;

    @JacksonXmlProperty(localName = "DESTINATION")
    private String destination;

    @JacksonXmlProperty(localName = "FUNCTIONID")
    private String functionId;

    @JacksonXmlProperty(localName = "ACTION")
    private String action;

    @JacksonXmlProperty(localName = "MSGSTAT")
    private String msgStat;
}