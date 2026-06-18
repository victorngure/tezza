package com.mwananchigo.productservice.dynamics.response;

import com.mwananchigo.productservice.dto.ChargeDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class ChargeResponseBuilder {

    private static final Logger log = LoggerFactory.getLogger(ChargeResponseBuilder.class);

    public List<ChargeDTO> parse(String soapResponse, String codeUnit) {
        List<ChargeDTO> charges = new ArrayList<>();

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new InputSource(new StringReader(soapResponse)));
            doc.getDocumentElement().normalize();

            XPathFactory xPathFactory = XPathFactory.newInstance();
            XPath xPath = xPathFactory.newXPath();

            String expr = "//*[local-name()='" + codeUnit + "_Result']/*[local-name()='return_value']";
            Node returnNode = (Node) xPath.evaluate(expr, doc, XPathConstants.NODE);

            if (returnNode != null) {
                String returnValue = returnNode.getTextContent().trim();
                log.debug("Raw return_value: {}", returnValue);

                // Each charge ends with {}
                String[] chargeRecords = returnValue.split("\\{}");

                for (String record : chargeRecords) {
                    if (record == null || record.trim().isEmpty()) continue;

                    ChargeDTO dto = parseKeyValueFormat(record);
                    if (dto != null) {
                        charges.add(dto);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error parsing SOAP response: {}", e.getMessage(), e);
            throw new RuntimeException("Error parsing SOAP response: " + e.getMessage(), e);
        }

        return charges;
    }

    private ChargeDTO parseKeyValueFormat(String record) {
        ChargeDTO dto = new ChargeDTO();
        String[] keyValuePairs = record.split("\\|");

        for (String pair : keyValuePairs) {
            String[] kv = pair.split(":", 2);
            if (kv.length != 2) continue;

            String key = kv[0].trim().toLowerCase();
            String value = kv[1].trim();

            try {
                switch (key) {
                    case "chargecode":
                        dto.setCode(value);
                        break;
                    case "description":
                        dto.setDescription(value);
                        break;
                    case "charge method":
                        dto.setMethod(value);
                        break;
                    case "charge amount":
                        dto.setAmount(new BigDecimal(value.replace(",", "")));
                        break;
                    case "percentage":
                        dto.setPercentage(new BigDecimal(value.replace(",", "")));
                        break;
                    default:
                        log.debug("Unknown key {} with value {}", key, value);
                }
            } catch (Exception e) {
                log.warn("Failed to parse key {} with value {}", key, value, e);
            }
        }

        return dto;
    }
}
