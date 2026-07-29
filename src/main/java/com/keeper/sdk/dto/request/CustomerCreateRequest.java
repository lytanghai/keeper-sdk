package com.keeper.sdk.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CustomerCreateRequest {

    @JsonProperty("request_medium")
    private String requestMedium;

    @JsonProperty("channel_code")
    private String channelCode;

    @JsonProperty("branch_code")
    private String branchCode;

    @JsonProperty("strWingNo")
    private String strWingNo;

    @JsonProperty("issued_country")
    private String issuedCountry;

    @JsonProperty("dob")
    private String dob;

    @JsonProperty("firstName")
    private String firstName;

    @JsonProperty("lastName")
    private String lastName;

    @JsonProperty("last_name_kh")
    private String lastNameKh;

    @JsonProperty("first_name_kh")
    private String firstNameKh;

    @JsonProperty("title")
    private String title;

    @JsonProperty("gender")
    private String gender;

    @JsonProperty("issued_date")
    private String issuedDate;

    @JsonProperty("isFullId")
    private String isFullId;

    @JsonProperty("nationality")
    private String nationality;

    @JsonProperty("banking_purpose")
    private String bankingPurpose;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("name_of_workplace")
    private String nameOfWorkplace;

    @JsonProperty("peps_status")
    private String pepsStatus;

    @JsonProperty("resident")
    private String resident;

    @JsonProperty("minor")
    private String minor;

    @JsonProperty("guardian")
    private String guardian;

    @JsonProperty("idType")
    private String idType;

    @JsonProperty("idNumber")
    private String idNumber;

    @JsonProperty("account_class")
    private String accountClass;

    @JsonProperty("account_type")
    private String accountType;

    @JsonProperty("relation_id")
    private String relationId;

    @JsonProperty("referral_code")
    private String referralCode;

    @JsonProperty("kit_number")
    private String kitNumber;

    @JsonProperty("tracking_number")
    private String trackingNumber;

    @JsonProperty("register_wing_no")
    private String registerWingNo;

    @JsonProperty("short_name")
    private String shortName;

    @JsonProperty("register_by")
    private String registerBy;

    @JsonProperty("register_name")
    private String registerName;

    @JsonProperty("master_account_id")
    private String registerMasterAccountId;

    @JsonProperty("promo_code")
    private String promoCode;

    @JsonProperty("main_user")
    private String mainUser;

    @JsonProperty("subscription_package")
    private String subscriptionPackage;

    @JsonProperty("correl_id")
    private String correlationId;

    @JsonProperty("employee_id")
    private String employeeId;

    @JsonProperty("strMsisdn")
    private String strMsisdn;

    @JsonProperty("telephone")
    private String telephone;

    @JsonProperty("payer_account_no")
    private String payerAccountNo;

    @JsonProperty("register_date")
    private String registerDate;

    @JsonProperty("operation_mode")
    private String operationMode;

    @JsonProperty("customer_category")
    private String customerCategory;

    @JsonProperty("class_of_service")
    private String classOfService;

    @JsonProperty("channel")
    private String channel;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @JsonProperty("subscription_charge_to")
    private String chargeFrom;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @JsonProperty("subscription_auto_renewal")
    private String subAutoRenewal;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @JsonProperty("subscription_opt_out")
    private String subOptOut;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @JsonProperty("retailer_account")
    private boolean retailerAccount;

    @JsonProperty("passport_issue_date")
    private String passportIssueDate;

    @JsonProperty("kcy_file_uuid")
    private String kycFileUuid;

    @JsonProperty("key")
    private String key;

    @JsonProperty("request_id")
    private String requestId;


    @JsonProperty("marital_status")
    private String maritalStatus;

    @JsonProperty("id_expiry_date")
    private String idExpiryDate;

    @JsonProperty("source_of_fund")
    private String sourceOfFund;

    @JsonProperty("monthly_avg_income")
    private String monthlyAvgIncome;

    @JsonProperty("sector")
    private String sector;

    @JsonProperty("occupationId")
    private String occupationId;

    @JsonProperty("company_name")
    private String companyName;

    @JsonProperty("company_address")
    private String companyAddress;

    @JsonProperty("job_longevity")
    private String jobLongevity;

    @JsonProperty("us_tin")
    private String usTin;

    @JsonProperty("aml_check")
    private String amlCheck;

    @JsonProperty("aml_verification")
    private String amlVerification;

    @JsonProperty("aml_risk_level")
    private String amlRiskLevel;

    @JsonProperty("aml_remark")
    private String amlRemark;

    @JsonProperty("employment_id")
    private String employmentBookId;

    @JsonProperty("selfie")
    private String selfie;

    @JsonProperty("hyperlink_pic_1")
    private String hyperlinkPic;

    @JsonProperty("shop")
    private String hyperlinkShop;

    @JsonProperty("universal_contract_accept_date")
    private String uniContAcceptDate;

    @JsonProperty("universal_contract_accept_channel")
    private String uniContAcceptChannel;

    @JsonProperty("mob_isd_code")
    private String mobIsdCode;

}
