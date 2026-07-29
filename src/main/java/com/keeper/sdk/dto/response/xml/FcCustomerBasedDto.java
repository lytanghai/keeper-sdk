package com.keeper.sdk.dto.response.xml;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class FcCustomerBasedDto {

    private FcCustomerBasedDto() {
        throw new IllegalStateException("Utility FcCustomerBasedDto class");
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustomerFullDto {

        @JacksonXmlProperty(localName = "PRIVATE_CUSTOMER")
        private String privateCustomer;

        @JacksonXmlProperty(localName = "CUSTNO")
        private String customerNumber;

        @JacksonXmlProperty(localName = "CTYPE")
        private String customerType;

        @JacksonXmlProperty(localName = "NAME")
        private String name;

        @JacksonXmlProperty(localName = "ADDRLN3")
        private String addressLine3;

        @JacksonXmlProperty(localName = "ADDRLN2")
        private String addressLine2;

        @JacksonXmlProperty(localName = "ADDRLN4")
        private String addressLine4;

        @JacksonXmlProperty(localName = "COUNTRY")
        private String country;

        @JacksonXmlProperty(localName = "SNAME")
        private String shortName;

        @JacksonXmlProperty(localName = "NLTY")
        private String nationality;

        @JacksonXmlProperty(localName = "LBRN")
        private String branch;

        @JacksonXmlProperty(localName = "CCATEG")
        private String customerCategory;

        @JacksonXmlProperty(localName = "FULLNAME")
        private String fullName;

        @JacksonXmlProperty(localName = "CIFCREATIONDT")
        private String cifCreationDate;

        @JacksonXmlProperty(localName = "AR_AP_TRACKING")
        private String arApTracking;

        @JacksonXmlProperty(localName = "UIDNAME")
        private String uidName;

        @JacksonXmlProperty(localName = "UIDVAL")
        private String uidValue;

        @JacksonXmlProperty(localName = "FROZEN")
        private String frozen;

        @JacksonXmlProperty(localName = "DEAD")
        private String dead;

        @JacksonXmlProperty(localName = "WHRUNKN")
        private String whrUnknown;

        @JacksonXmlProperty(localName = "MEDIA")
        private String media;

        @JacksonXmlProperty(localName = "LOC")
        private String location;

        @JacksonXmlProperty(localName = "MAILRSREQD")
        private String mailRsRequired;

        @JacksonXmlProperty(localName = "FXNETTCUST")
        private String fxNetCustomer;

        @JacksonXmlProperty(localName = "CRMCUST")
        private String crmCustomer;

        @JacksonXmlProperty(localName = "RELPRICING")
        private String relPricing;

        @JacksonXmlProperty(localName = "MT920_STMT")
        private String mt920Statement;

        @JacksonXmlProperty(localName = "FLGJOINT")
        private String flagJoint;

        @JacksonXmlProperty(localName = "CREATEACC")
        private String createAccount;

        @JacksonXmlProperty(localName = "TRACK_LIMITS")
        private String trackLimits;

        @JacksonXmlProperty(localName = "LIABID")
        private String liabilityId;

        @JacksonXmlProperty(localName = "FLGUTLTYPRVDR")
        private String flagUtilityProvider;

        @JacksonXmlProperty(localName = "CHKDIGITVALREQD")
        private String checkDigitValidationRequired;

        @JacksonXmlProperty(localName = "FTACCASOF")
        private String ftAccountAsOf;

        @JacksonXmlProperty(localName = "CUSTUNADV")
        private String customerUnadv;

        @JacksonXmlProperty(localName = "CONSTAXCERTRQD")
        private String consTaxCertRequired;

        @JacksonXmlProperty(localName = "INDTAXCERTRQD")
        private String indTaxCertRequired;

        @JacksonXmlProperty(localName = "CLSCCYALLWD")
        private String clsCcyAllowed;

        @JacksonXmlProperty(localName = "UDF4")
        private String udf4;

        @JacksonXmlProperty(localName = "UDF5")
        private String udf5;

        @JacksonXmlProperty(localName = "PIN_CODE")
        private String pinCode;

        @JacksonXmlProperty(localName = "INVESTCUST")
        private String investCustomer;

        @JacksonXmlProperty(localName = "SSTAFF")
        private String staff;

        @JacksonXmlProperty(localName = "SPECIAL_CUST")
        private String specialCustomer;

        @JacksonXmlProperty(localName = "CRS_CUST_TYPE")
        private String crsCustomerType;

        @JacksonXmlProperty(localName = "MAKER")
        private String maker;

        @JacksonXmlProperty(localName = "MAKERSTAMP")
        private String makerStamp;

        @JacksonXmlProperty(localName = "CHECKER")
        private String checker;

        @JacksonXmlProperty(localName = "CHECKERSTAMP")
        private String checkerStamp;

        @JacksonXmlProperty(localName = "MODNO")
        private String modificationNumber;

        @JacksonXmlProperty(localName = "TXNSTAT")
        private String transactionStatus;

        @JacksonXmlProperty(localName = "AUTHSTAT")
        private String authorizationStatus;

        @JacksonXmlProperty(localName = "Custpersonal")
        private CustomerPersonalDto customerPersonal;

        @JacksonXmlProperty(localName = "Cust-Liab")
        private CustomerLiabilityDto customerLiability;

        @JacksonXmlProperty(localName = "Custmis")
        private CustMisDto custMis;

        @JacksonXmlProperty(localName = "Jointcustomer")
        private JointCustomerDto jointCustomer;

        @JacksonXmlProperty(localName = "Cust-Acc-Det")
        private CustAccDetDto custAccDetDto;

        @JacksonXmlProperty(localName = "Custaccdet")
        private CustAccDetWithDetailsDto custAccDetWithDetails;

        @JacksonXmlProperty(localName = "Custacdetail")
        private CustAcDetailDto custAcDetail;

        @JacksonXmlProperty(localName = "Master")
        private CustomerMaster customerMaster;

    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustomerPersonalDto {

        @JacksonXmlProperty(localName = "FSTNAME")
        private String firstName;

        @JacksonXmlProperty(localName = "LSTNAME")
        private String lastName;

        @JacksonXmlProperty(localName = "DOB")
        private String dateOfBirth;

        @JacksonXmlProperty(localName = "GENDR")
        private String gender;

        @JacksonXmlProperty(localName = "DADD1")
        private String addressLine1;

        @JacksonXmlProperty(localName = "DADD2")
        private String addressLine2;

        @JacksonXmlProperty(localName = "DADD3")
        private String addressLine3;

        @JacksonXmlProperty(localName = "DADD4")
        private String addressLine4;

        @JacksonXmlProperty(localName = "DPIN_CODE")
        private String pinCode;

        @JacksonXmlProperty(localName = "RESSTATUS")
        private String residenceStatus;

        @JacksonXmlProperty(localName = "MOBNUM")
        private String mobileNumber;

        @JacksonXmlProperty(localName = "LANG")
        private String language;

        @JacksonXmlProperty(localName = "TITLE")
        private String title;

        @JacksonXmlProperty(localName = "PLACEOFBIRTH")
        private String placeOfBirth;

        @JacksonXmlProperty(localName = "Custdomestic")
        private CustDomesticDto custDomestic;

        @JacksonXmlProperty(localName = "Custprof")
        private CustProfDto custProf;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustDomesticDto {

        @JacksonXmlProperty(localName = "CUSTNO")
        private String customerNumber;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustProfDto {

        @JacksonXmlProperty(localName = "CUSTNO")
        private String customerNumber;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustomerLiabilityDto {

        @JacksonXmlProperty(localName = "LIABILITY_NUMBER")
        private String liabilityNumber;

        @JacksonXmlProperty(localName = "LIABILTY_NAME")
        private String liabilityName;

        @JacksonXmlProperty(localName = "LIAB_BRANCH")
        private String liabilityBranch;

        @JacksonXmlProperty(localName = "LIAB_CCY")
        private String liabilityCurrency;

        @JacksonXmlProperty(localName = "OVERLIMIT")
        private String overLimit;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustMisDto {

        @JacksonXmlProperty(localName = "CUST")
        private String cust;

        @JacksonXmlProperty(localName = "CUSTNO")
        private String custNo;

        @JacksonXmlProperty(localName = "BRNCD")
        private String branchCode;

        @JacksonXmlElementWrapper(useWrapping = false)
        @JacksonXmlProperty(localName = "Customermis")
        private List<CustomerMisDto> customerMis;

        @JacksonXmlElementWrapper(useWrapping = false)
        @JacksonXmlProperty(localName = "Compositemis")
        private List<CompositeMisDto> compositeMis;

    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustomerMisDto {

        @JacksonXmlProperty(localName = "MISCLS")
        private String misClass;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CompositeMisDto {

        @JacksonXmlProperty(localName = "MISCLS")
        private String misClass;
    }


    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class JointCustomerDto {

        @JacksonXmlProperty(localName = "CUSTNO")
        private String customerNumber;
    }


    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustAccDetDto {

        @JacksonXmlProperty(localName = "CUSTNO")
        private String customerNumber;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustAccDetWithDetailsDto {

        @JacksonXmlProperty(localName = "CUSTNO")
        private String customerNumber;

        @JacksonXmlElementWrapper(useWrapping = false)
        @JacksonXmlProperty(localName = "Relationship-Linkage")
        private List<RelationshipLinkageDto> relationshipLinkages;

        @JacksonXmlElementWrapper(useWrapping = false)
        @JacksonXmlProperty(localName = "Reverse-Relationship")
        private List<ReverseRelationshipDto> reverseRelationships;

    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class RelationshipLinkageDto {

        @JacksonXmlProperty(localName = "CUSTOMER")
        private String customer;

        @JacksonXmlProperty(localName = "RELATIONSHIP")
        private String relationship;

        @JacksonXmlProperty(localName = "INHERIT")
        private String inherit;

        @JacksonXmlProperty(localName = "DESCP")
        private String description;

        @JacksonXmlProperty(localName = "CATEGORY")
        private String category;

        @JacksonXmlProperty(localName = "APP_FOR_SIGNATURE")
        private String appForSignature;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ReverseRelationshipDto {

        @JacksonXmlProperty(localName = "INHERIT")
        private String inherit;

        @JacksonXmlProperty(localName = "REF_NO")
        private String referenceNumber;

        @JacksonXmlProperty(localName = "RELATIONSHIP")
        private String relationship;

        @JacksonXmlProperty(localName = "BRANCH")
        private String branch;

        @JacksonXmlProperty(localName = "CUSTOMER")
        private String customer;

        @JacksonXmlProperty(localName = "CATEGORY")
        private String category;

        @JacksonXmlProperty(localName = "DESC")
        private String description;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustAcDetailDto {

        @JacksonXmlProperty(localName = "CUSTNO")
        private String customerNumber;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustomerMaster {
        @JacksonXmlProperty(localName = "KEY_ID")
        private String keyId;
        @JacksonXmlProperty(localName = "FUNCTION_ID")
        private String functionId;
    }
}
