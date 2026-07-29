package com.keeper.sdk.service.handler;

import com.keeper.sdk.constant.ServiceConstant;
import com.keeper.sdk.dto.request.CustomerCreateRequest;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.BeanMap;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringWriter;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerXmlPayloadHandlerService {

    private final Configuration freemarkerConfig;

    public String createCustomerNumberXmlPayload(CustomerCreateRequest customerCreateRequest, String templateName) {
        try {
            templateName = templateName.concat(".ftlh");
            Template template = freemarkerConfig.getTemplate(templateName, ServiceConstant.UTF_8);
            StringWriter writer = new StringWriter();
            template.process(new BeanMap(customerCreateRequest), writer);
            return writer.toString();
        } catch (IOException | TemplateException e) {
            log.error("Template {} processing failed: {}",templateName, e.getMessage());
        }
        return null;
    }

}
