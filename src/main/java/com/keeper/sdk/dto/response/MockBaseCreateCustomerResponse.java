package com.keeper.sdk.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Getter
@Setter
@JsonInclude(Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MockBaseCreateCustomerResponse {

	@JsonProperty("error_code")
	private String errorCode;

	@JsonProperty("message_desc")
	private String messageDescription;

	@JsonProperty("customer")
	private CreateCustomerResponse customerAccount;

}