package com.mwananchigo.loanservice.dynamics.response;

import com.mwananchigo.loanservice.dto.LoanDetailsDTO;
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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class LoanDetailsResponseBuilder {
    private static final Logger log = LoggerFactory.getLogger(LoanDetailsResponseBuilder.class);

    public LoanDetailsDTO parse(String soapResponse, String codeUnit) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new InputSource(new StringReader(soapResponse)));
            doc.getDocumentElement().normalize();

            XPathFactory xPathFactory = XPathFactory.newInstance();
            XPath xPath = xPathFactory.newXPath();

            // If codeUnit already contains "_Result", use it as-is, otherwise append it
            String nodeName = codeUnit.endsWith("_Result") ? codeUnit : codeUnit + "_Result";
            String expr = "//*[local-name()='" + nodeName + "']/*[local-name()='return_value']";
            log.debug("XPath expression: {}", expr);

            Node returnNode = (Node) xPath.evaluate(expr, doc, XPathConstants.NODE);

            if (returnNode != null) {
                String returnValue = returnNode.getTextContent().trim();
                log.debug("Raw return_value: {}", returnValue);

                // Remove the trailing {}
                String cleanedValue = returnValue.replace("{}", "").trim();

                // Handle return code prefix (e.g., "00|")
                if (cleanedValue.matches("^\\d+\\|.*")) {
                    cleanedValue = cleanedValue.substring(cleanedValue.indexOf('|') + 1);
                    log.debug("Cleaned return_value after removing return code: {}", cleanedValue);
                }

                return parseKeyValueFormat(cleanedValue);
            } else {
                log.error("Could not find node with XPath: {}", expr);
                log.debug("Full SOAP response: {}", soapResponse);
            }
        } catch (Exception e) {
            log.error("Error parsing SOAP response: {}", e.getMessage(), e);
            throw new RuntimeException("Error parsing SOAP response: " + e.getMessage(), e);
        }

        return null;
    }

    private LoanDetailsDTO parseKeyValueFormat(String record) {
        LoanDetailsDTO dto = new LoanDetailsDTO();
        String[] keyValuePairs = record.split("\\|");

        for (String pair : keyValuePairs) {
            String[] kv = pair.split(":", 2);
            if (kv.length != 2) continue;

            String key = kv[0].trim();
            String value = kv[1].trim();

            try {
                // Use case-insensitive comparison
                switch (key.toLowerCase()) {
                    case "loannumber":
                        dto.setLoanNumber(value);
                        break;
                    case "disbursementstatus":
                        dto.setDisbursementStatus(value);
                        break;
                    case "amount disbursed":
                        dto.setAmountDisbursed(parseBigDecimal(value));
                        break;
                    case "mpesareferencenumber":
                        dto.setMpesaReferenceNumber(value.isEmpty() ? null : value);
                        break;
                    case "disburt.date":
                        dto.setDisbursementDate(parseDate(value));
                        break;
                    case "processingfee":
                        dto.setProcessingFee(parseBigDecimal(value));
                        break;
                    case "outstandingprincipal":
                        dto.setOutstandingPrincipal(parseBigDecimal(value));
                        break;
                    case "outstandininterest":
                        dto.setOutstandingInterest(parseBigDecimal(value));
                        break;
                    case "loanpenaltybalance":
                        dto.setPenaltyAmount(parseBigDecimal(value));
                        break;
                    case "outstandingbalance":
                        dto.setTotalOutstandingBalance(parseBigDecimal(value));
                        break;
                    case "inst":
                        // Add installment handling if needed in DTO
                        // dto.setInstallment(Integer.parseInt(value));
                        log.debug("Installment value: {}", value);
                        break;
                    case "amountdues":
                        dto.setAmountDues(parseBigDecimal(value));
                        break;
                    case "amountpaid":
                        dto.setAmountPaid(parseBigDecimal(value));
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

    private String parseDate(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yy");
        LocalDate date = LocalDate.parse(value, formatter);

        return date.toString();
    }
}
