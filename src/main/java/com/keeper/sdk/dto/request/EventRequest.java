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
public class EventRequest {
    private String event;
    private String channel;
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

        @JsonProperty("customer_no")
        private String customerNo;

        @JsonProperty("account_desc")
        private String accountDesc;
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

        // Digital Loan
        @JsonProperty("loan_account")
        private String loanAccount;

        @JsonProperty("loan_amount")
        private String loanAmount;

        @JsonProperty("loan_currency")
        private String loanCurrency;

        @JsonProperty("loan_term")
        private String loanTerm;

        @JsonProperty("disbursement_on")
        private String disbursementOn;

        // CUSTOMER CIF
        @JsonProperty("account_no")
        private String accountNo;

        @JsonProperty("deposit_tenor_month")
        private String depositTenorMonth;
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
