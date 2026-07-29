package com.keeper.sdk.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class TransactionRequest {
    private String event;
    private String channel;
    @JsonProperty("retry_count")
    private Integer retryCount = 0;
    private Payload payload;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class Payload {

        @JsonProperty("master_account_id")
        private String masterAccountId;

        private UserType sender;
        private UserType receiver;

        @JsonProperty("transaction_id")
        private String transactionId;

        @JsonProperty("transaction_ref")
        private String transactionRef;

        @JsonProperty("transaction_date")
        private String transactionDate;

        private String amount;
        private String currency;

        @JsonProperty("service_type")
        private String serviceType;

        @JsonProperty("service_sub_type")
        private String serviceSubType;

        @JsonProperty("branch_code")
        private String branchCode;

        private double latitude;
        private double longitude;

        @JsonProperty("phone_number")
        private String phoneNumber;

        @JsonProperty("additional_info")
        private Map<String,Object> additionalInfo;

    }
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class UserType {
        @JsonProperty("account_no")
        private String accountNo;

        @JsonProperty("customer_no")
        private String customerNo;

        @JsonProperty("account_desc")
        private String accountDesc;
    }

}
