package com.keeper.sdk.dto.response.json;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(content = JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerResponse {

    @JsonProperty("private_customer")
    private String privateCustomer;
    @JsonProperty("customer_no")
    private String customerNo;
    @JsonProperty("type")
    private String type;
    @JsonProperty("name")
    private String name;
    @JsonProperty("address")
    private String address;
    @JsonProperty("country")
    private String country;
    @JsonProperty("short_name")
    private String shortName;
    @JsonProperty("nationality")
    private String nationality;
    @JsonProperty("branch_code")
    private String branchCode;
    @JsonProperty("customer_category")
    private String customerCategory;
    @JsonProperty("full_name")
    private String fullName;
    @JsonProperty("creation")
    private String creation;
    @JsonProperty("ar_ap_tracking")
    private String arAPTracking;
    @JsonProperty("frozen")
    private String frozen;
    @JsonProperty("deceased")
    private String deceased;
    @JsonProperty("media")
    private String media;
    @JsonProperty("location")
    private String location;
    @JsonProperty("fx_netting_customer")
    private String fxNettingCustomer;
    @JsonProperty("crm_customer")
    private String crmCustomer;
    @JsonProperty("joint_customer")
    private String jointCustomer;
    @JsonProperty("track_limits")
    private String trackLimits;
    @JsonProperty("liability_id")
    private String liabilityId;
    @JsonProperty("limit_currency")
    private String limitCurrency;
    @JsonProperty("pin_code")
    private String pinCode;
    @JsonProperty("marker")
    private String marker;

    @JsonProperty("cust_personal")
    private CustomerPersonalData customerPersonalData;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CustomerPersonalData {
        @JsonProperty("first_name")
        private String firstName;

        @JsonProperty("last_name")
        private String lastName;

        @JsonProperty("date_birth")
        private String dateOfBirth;

        @JsonProperty("gender")
        private String gender;

        @JsonProperty("domicile_address_1")
        private String addressLine1;

        @JsonProperty("domicile_address_2")
        private String addressLine2;

        @JsonProperty("domicile_address_3")
        private String addressLine3;

        @JsonProperty("domicile_address_4")
        private String addressLine4;

        @JsonProperty("pin_code")
        private String pinCode;

        @JsonProperty("residence_status")
        private String residenceStatus;

        @JsonProperty("mobile_number")
        private String mobileNumber;

        @JsonProperty("language")
        private String language;

        @JsonProperty("title")
        private String title;

        @JsonProperty("placeOf_birth")
        private String placeOfBirth;
    }

}