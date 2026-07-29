package com.keeper.sdk.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LogJsonUtils {

	private LogJsonUtils() {
	}

	public static <T> String convertRequestToJson(T request) {
		try {
			ObjectMapper objectMapper = ApplicationContextCustomUtils.getBean("objectMapper", ObjectMapper.class);
			objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
			objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
			return objectMapper.writeValueAsString(request);
		} catch (JsonProcessingException e) {
			log.error("Error converting request to JSON: {}", e.getMessage());
		}
		return null;
	}

}