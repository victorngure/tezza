package com.tezza.userservice.integration.dynamics.response;

import com.tezza.userservice.dto.LoanHistoryDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import java.math.BigDecimal;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.StringReader;

@Component
public class LoanHistoryResponseBuilder {
    private static final Logger log = LoggerFactory.getLogger(LoanHistoryResponseBuilder.class);

    public LoanHistoryDTO parse(String soapResponse, String codeUnit) {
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

                String[] segments = returnValue.split("\\|", 2);
                String statusCode = segments.length > 0 ? segments[0].trim() : "";
                String payload = segments.length > 1 ? segments[1].trim() : "";

                if (!"00".equals(statusCode)) {
                    log.info("Request failed with code {} and message: {}", statusCode, payload);
                    return null;
                }

                // Remove trailing curly braces and extract contents if present
                String curlyContent = null;
                if (payload.matches(".*\\{.*\\}$")) {
                    int left = payload.lastIndexOf('{');
                    int right = payload.lastIndexOf('}');
                    if (left != -1 && right > left) {
                        curlyContent = payload.substring(left + 1, right).trim();
                        payload = payload.substring(0, left).trim();
                    }
                }

                // Only one record expected
                LoanHistoryDTO dto = parseKeyValueFormat(payload);
                // Optionally: dto.setCurlyContent(curlyContent); // if your DTO supports it
                return dto;
            }
        } catch (Exception e) {
            log.debug("Error parsing SOAP response: {}", e.getMessage());
            throw new RuntimeException("Error parsing SOAP response: " + e.getMessage(), e);
        }

        return null;
    }

    private LoanHistoryDTO parseKeyValueFormat(String record) {
        LoanHistoryDTO dto = new LoanHistoryDTO();
        String[] keyValuePairs = record.split("\\|");

        for (String pair : keyValuePairs) {
            String[] kv = pair.split(":", 2);
            if (kv.length != 2) continue;

            String key = kv[0].trim().toLowerCase();
            String value = kv[1].trim().replace(",", "");

            switch (key) {
                case "totalloancount":
                    dto.setTotalLoans(Long.valueOf(value));
                    break;
                case "activeloancount":
                    dto.setActiveLoans(Long.valueOf(value));
                    break;
                case "currentloanbalance":
                    dto.setCurrentLoanBalance(new BigDecimal(value));
                    break;
                case "totalloanbalance":
                    dto.setTotalLoanBalance(new BigDecimal(value));
                    break;
                case "highestapprovedamount":
                    dto.setHighestApprovedAmount(new BigDecimal(value));
                    break;
                case "currentdaysinarrears":
                    dto.setCurrentDaysInArrears(Long.valueOf(value));
                    break;
                default:
                    log.debug("Unknown key {} with value {}", key, value);
            }
        }
        return dto;
    }
}