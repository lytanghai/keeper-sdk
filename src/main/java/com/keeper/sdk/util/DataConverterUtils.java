package com.keeper.sdk.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.dom4j.DocumentHelper;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

import java.io.StringReader;
import java.io.StringWriter;


public class DataConverterUtils<T> {


    @SuppressWarnings("unchecked")
    public static <T> T convertXmlToDto(String xmlContent, Class<T> dtoClass) {
        try {
            JAXBContext context = JAXBContext.newInstance(dtoClass);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            StringReader reader = new StringReader(xmlContent);
            return (T) unmarshaller.unmarshal(reader);
        } catch (Exception e) {
            DataConverterUtils.throwRuntimeException("Error converting XML to DTO: " + e.getMessage(), e);
        }
        return null;
    }

    public static <T> T convertXmlContentToDto(String xmlContent, Class<T> dtoClass) {
        if (xmlContent == null || xmlContent.trim().isEmpty()) {
            throw new IllegalArgumentException("XML content cannot be null or empty");
        }
        try {
            XmlMapper xmlMapper = ApplicationContextCustomUtils.getBeanName(XmlMapper.class);
            return xmlMapper.readValue(xmlContent, dtoClass);
        } catch (Exception e) {
            DataConverterUtils.throwRuntimeException("Error converting XML content to DTO: " + e.getMessage(), e);
        }
        return null;
    }

    public String convertDtoToJson(T dto) {
        try {
            ObjectMapper objectMapper = ApplicationContextCustomUtils.getBeanName(ObjectMapper.class);
            return objectMapper.writeValueAsString(dto);
        } catch (Exception e) {
            DataConverterUtils.throwRuntimeException("Error converting DTO to JSON: " + e.getMessage(), e);
        }
        return null;
    }

    private static void throwRuntimeException(String message, Exception ex) {
        throw new IllegalArgumentException(message, ex);
    }

    public static String prettyXml(String xmlString) {
        try {
            OutputFormat format = OutputFormat.createPrettyPrint();
            format.setIndentSize(4);
            format.setSuppressDeclaration(false);
            format.setEncoding("UTF-8");

            org.dom4j.Document document = DocumentHelper.parseText(xmlString);
            StringWriter sw = new StringWriter();
            XMLWriter writer = new XMLWriter(sw, format);
            writer.write(document);
            return sw.toString();
        } catch (Exception e) {
            return xmlString;
        }
    }

}