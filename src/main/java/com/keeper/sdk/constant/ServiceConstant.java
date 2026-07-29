package com.keeper.sdk.constant;

public class ServiceConstant {

    private ServiceConstant() {
        throw new IllegalStateException("Utility FlexcubeConstant class");
    }

    public static final String FC_NAMESPACE_ENVELOPE = "http://schemas.xmlsoap.org/soap/envelope/";
    public static final String FC_NAMESPACE_FCUBS_RT_SERVICE = "http://fcubs.ofss.com/service/FCUBSRTService";
    public static final String FC_NAMESPACE_FCUBS_CUSTOMER_SERVICE = "http://fcubs.ofss.com/service/FCUBSCustomerService";

    public static final String CREATED_SUCCESS = "Created Successfully";
    public static final String FC_TXN_FAIL_MESSAGE = "Transaction failed due to an unknown error";
    public static final String TXN_SUCCESS = "SUCCESS";

    public static final String FC_TXN_UNKNOW_ERROR = "UNKNOW-ERROR";
    public static final String FC_TXN_FAILURE = "FAILURE";
    public static final String FC_TXN_SUCCESS_CODE = "SUC-000";

    public static final String UTF_8 = "utf-8";

}
