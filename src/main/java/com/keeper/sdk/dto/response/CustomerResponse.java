package com.keeper.sdk.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerResponse {

    @JsonProperty("new_cif")
    private boolean newCif;

    @JsonProperty("customer_no")
    private String customerNo;

    @JsonProperty("flag_account_opening")
    private String flagAccountOpening;
}
