package com.keeper.sdk.dto.json;

import com.keeper.sdk.constant.ServiceConstant;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class FlexcubeErrorDto {

    private Map<String, String> errors = new HashMap<>();

    public String concatenateErrors() {
        StringBuilder result = new StringBuilder();
        if (errors != null && !errors.isEmpty()) {
            errors.forEach((key, value) -> result.append(key).append(": ").append(value).append(", "));
            result.setLength(result.length() - 2);
        }
        return result.toString();
    }

    public String getFirstKey() {
        if (errors != null && !errors.isEmpty()) {
            return errors.keySet().iterator().next();
        }
        return ServiceConstant.FC_TXN_FAILURE;
    }

    public String getFirstValue() {
        if (errors != null && !errors.isEmpty()) {
            return errors.values().iterator().next();
        }
        return ServiceConstant.FC_TXN_FAIL_MESSAGE;
    }

}
