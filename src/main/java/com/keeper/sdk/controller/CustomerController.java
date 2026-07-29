package com.keeper.sdk.controller;

import com.keeper.sdk.dto.json.BaseDataResponseDto;
import com.keeper.sdk.dto.request.CustomerCreateRequest;
import com.keeper.sdk.service.CustomerService;
import com.keeper.sdk.util.LogJsonUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@Slf4j
@AllArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    //sample
//    {
//        "channel_code": "MOBAPP",
//            "branch_code": "002",
//            "strWingNo": "0965525760",
//            "issued_country": "KH",
//            "dob": "1997-01-09",
//            "firstName": "LY",
//            "lastName": "TANGHAI",
//            "issued_date": "2019-02-22",
//            "isFullId": "Y",
//            "nationality": "KH",
//            "banking_purpose": "BP_LENDING",
//            "currency": "KHR",
//            "resident": "R",
//            "last_name_kh": "Manuel",
//            "strMsisdn": "093606872",
//            "first_name_kh": "Gonçalves dos Santos",
//            "request_medium": "MOBAPP",
//            "title": "Mr",
//            "gender": "M",
//            "idNumber": "KYC936068XB03",
//            "idType": "ID_NATIONAL",
//            "registered_address": {
//        "countryId": "KH",
//                "villageName": "Krang Chachat",
//                "communeId": "COMM_479",
//                "communeName": "Moha Sang",
//                "districtId": "DIST_064",
//                "districtName": "Phnum Sruoch",
//                "provinceId": "PROV_011",
//                "provinceName": "Kampong Speu",
//                "pin_code": "00000"
//    },
//        "birth_address": {
//        "countryId": "KH",
//                "villageName": "Krang Chachat",
//                "communeId": "COMM_479",
//                "communeName": "Moha Sang",
//                "districtId": "DIST_064",
//                "districtName": "Phnum Sruoch",
//                "provinceId": "PROV_011",
//                "provinceName": "Kampong Speu",
//                "pin_code": "00000",
//                "place_of_birth": "Kampong Speu"
//    },
//        "account_class": null,
//            "account_type": "CURRENT",
//            "register_wing_no": "098765432",
//            "short_name": "QA22 Testing",
//            "register_by": "098765432",
//            "register_name": "098765432",
//            "customer_category": "GEN_CUS",
//            "retailer_account": false,
//            "subscription_package": "SUB90",
//            "correl_id": "68551c7a71b70e4e3d7462f10a571313",
//            "kit_number": "",
//            "tracking_number": "",
//            "relation_id": null,
//            "referral_code": null,
//            "master_account_id": null,
//            "promo_code": null,
//            "main_user": null,
//            "employee_id": null,
//            "telephone": null,
//            "payer_account_no": null,
//            "passport_issue_date": null,
//            "marital_status": "MRM",
//            "id_expiry_date": "2028-01-18",
//            "source_of_fund": "SOF_OWN_BUS",
//            "monthly_avg_income": "ML_AVG_3",
//            "sector": "WATER_SUPPLY_SEC_ID",
//            "occupationId": "OCC_SELFEMP",
//            "company_name": "Developer",
//            "company_address": "Phnom Penh",
//            "job_longevity": "1",
//            "us_tin": null,
//            "aml_check": null,
//            "aml_verification": null,
//            "aml_risk_level": null,
//            "aml_remark": null,
//            "employment_id": null,
//            "minor": "N",
//            "guardian": "Junior",
//            "selfie": "SELFIE_VAL",
//            "hyperlink_pic_1": null,
//            "shop": "3333"
//    }

    @PostMapping("/create/customer")
    public ResponseEntity<Mono<BaseDataResponseDto>> createCustomer(@RequestBody CustomerCreateRequest customerCreateRequest) {
        log.info("Received request to create customer: {}", LogJsonUtils.convertRequestToJson(customerCreateRequest));
        return new ResponseEntity<>(
                customerService.createCustomerNumber(customerCreateRequest), HttpStatus.OK
        );
    }
}
