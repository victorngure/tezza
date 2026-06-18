package com.mwananchigo.dispatcher.integration.dynamics.response;

import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;

import com.mwananchigo.dispatcher.dto.B2CTransactionDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

@Component
public class B2CDisbursementResponseBuilder {
    private static final Logger log = LoggerFactory.getLogger(B2CDisbursementResponseBuilder.class);

    /**
     * Parse B2C transaction response containing multiple records
     * @param soapResponse The SOAP XML response
     * @param codeUnit The code unit name (e.g., "B2CPAYBILL")
     * @return List of B2CTransactionDTO objects
     */
    public List<B2CTransactionDTO> parse(String soapResponse, String codeUnit) {
        List<B2CTransactionDTO> transactions = new ArrayList<>();

        try {
            String returnValue = extractReturnValue(soapResponse, codeUnit);

            if (returnValue == null) {
                log.debug("No return value found in SOAP response.");
                return transactions;
            }

            // Split by {} to get individual records
            String[] records = returnValue.split("\\{\\}");

            for (String record : records) {
                if (record.trim().isEmpty()) continue;

                String cleanedRecord = cleanRecord(record.trim());
                B2CTransactionDTO dto = parseKeyValueFormat(cleanedRecord);
                if (dto != null) {
                    transactions.add(dto);
                }
            }

            log.debug("Parsed {} B2C transactions", transactions.size());
        } catch (Exception e) {
            log.error("Error parsing B2C SOAP response: {}", e.getMessage(), e);
            throw new RuntimeException("Error parsing B2C SOAP response: " + e.getMessage(), e);
        }

        return transactions;
    }

    public String extractReturnValue(String soapResponse, String codeUnit) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new InputSource(new StringReader(soapResponse)));
            doc.getDocumentElement().normalize();

            XPathFactory xPathFactory = XPathFactory.newInstance();
            XPath xPath = xPathFactory.newXPath();

            String nodeName = codeUnit.endsWith("_Result") ? codeUnit : codeUnit + "_Result";
            String expr = "//*[local-name()='" + nodeName + "']/*[local-name()='return_value']";
            log.debug("XPath expression: {}", expr);

            Node returnNode = (Node) xPath.evaluate(expr, doc, XPathConstants.NODE);

            if (returnNode == null) {
                log.error("Could not find node with XPath: {}", expr);
                log.debug("Full SOAP response: {}", soapResponse);
                return null;
            }

            String returnValue = returnNode.getTextContent();
            return returnValue == null ? null : returnValue.trim();
        } catch (Exception e) {
            log.error("Error extracting B2C return_value from SOAP response: {}", e.getMessage(), e);
            throw new RuntimeException("Error extracting B2C return_value from SOAP response: " + e.getMessage(), e);
        }
    }

    /**
     * Clean a record by removing return code prefix
     * Handles both "00|" and "00" prefixes
     */
    private String cleanRecord(String record) {
        String cleaned = record;

        // Handle return code with pipe: "00|Loan Number:..."
        if (cleaned.matches("^\\d+\\|.*")) {
            cleaned = cleaned.substring(cleaned.indexOf('|') + 1);
            log.debug("Cleaned record after removing return code with pipe: {}", cleaned);
        }
        // Handle return code without pipe: "00Loan Number:..."
        else if (cleaned.matches("^\\d+[A-Za-z].*")) {
            // Find where the digits end and letters begin
            int i = 0;
            while (i < cleaned.length() && Character.isDigit(cleaned.charAt(i))) {
                i++;
            }
            cleaned = cleaned.substring(i);
            log.debug("Cleaned record after removing return code without pipe: {}", cleaned);
        }

        return cleaned;
    }

    /**
     * Parse B2C transaction key-value format
     */
    private B2CTransactionDTO parseKeyValueFormat(String record) {
        B2CTransactionDTO dto = new B2CTransactionDTO();
        String[] keyValuePairs = record.split("\\|");

        for (String pair : keyValuePairs) {
            String[] kv = pair.split(":", 2);
            if (kv.length != 2) continue;

            String key = kv[0].trim();
            String value = kv[1].trim();

            try {
                switch (key.toLowerCase()) {
                    case "loan number":
                        dto.setBusinessReferenceNumber(value);
                        break;
                    case "phonenumber":
                        dto.setMsisdn(value.isEmpty() ? null : value);
                        break;
                    case "amount":
                        dto.setAmount(parseBigDecimal(value));
                        break;
                    default:
                        log.debug("Unknown key '{}' with value '{}'", key, value);
                }
            } catch (Exception e) {
                log.warn("Failed to parse key '{}' with value '{}'", key, value, e);
            }
        }

        return dto;
    }

    private BigDecimal parseBigDecimal(String value) {
        if (value == null || value.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(value.replace(",", ""));
    }
}
