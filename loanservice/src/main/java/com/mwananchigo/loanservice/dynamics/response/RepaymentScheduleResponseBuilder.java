package com.mwananchigo.loanservice.dynamics.response;

import com.mwananchigo.loanservice.dto.RepaymentScheduleDTO;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.util.DateFormatter;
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
public class RepaymentScheduleResponseBuilder {
    private static final Logger log = LoggerFactory.getLogger(RepaymentScheduleResponseBuilder.class);

    public List<RepaymentScheduleDTO> parse(String soapResponse, String codeUnit) {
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

            if (returnNode != null) {
                String returnValue = returnNode.getTextContent().trim();
                log.debug("Raw return_value: {}", returnValue);

                return parseMultipleRecords(returnValue);
            }
        } catch (Exception e) {
            log.error("Error parsing SOAP response: {}", e.getMessage(), e);
            throw new RuntimeException("Error parsing SOAP response: " + e.getMessage(), e);
        }

        return new ArrayList<>();
    }

    private List<RepaymentScheduleDTO> parseMultipleRecords(String returnValue) {
        List<RepaymentScheduleDTO> schedules = new ArrayList<>();

        // Split by {} to get individual records
        String[] records = returnValue.split("\\{\\}");

        for (String record : records) {
            String cleanedRecord = record.trim();
            if (!cleanedRecord.isEmpty()) {
                RepaymentScheduleDTO dto = parseKeyValueFormat(cleanedRecord);
                if (dto != null) {
                    schedules.add(dto);
                }
            }
        }

        log.debug("Parsed {} repayment schedule records", schedules.size());
        return schedules;
    }

    private RepaymentScheduleDTO parseKeyValueFormat(String record) {
        RepaymentScheduleDTO dto = new RepaymentScheduleDTO();
        dto.setStatus(Constants.PENDING);
        dto.setAmountPaid(BigDecimal.ZERO);

        String[] keyValuePairs = record.split("\\|");

        for (String pair : keyValuePairs) {
            String[] kv = pair.split(":", 2);
            if (kv.length != 2) continue;

            String key = kv[0].trim().toLowerCase();
            String value = kv[1].trim();

            try {
                switch (key) {
                    case "inst":
                        dto.setInstallmentNumber(Integer.parseInt(value));
                        break;
                    case "due":
                        dto.setDueDate(DateFormatter.parseToDdMmYyyy(value));
                        break;
                    case "principal":
                        dto.setPrincipalAmount(parseBigDecimal(value));
                        break;
                    case "interest":
                        dto.setInterestAmount(parseBigDecimal(value));
                        break;
                    case "total":
                        dto.setTotalAmount(parseBigDecimal(value));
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

    private BigDecimal parseBigDecimal(String value) {
        if (value == null || value.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(value.replace(",", ""));
    }
}
