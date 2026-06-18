package com.tezza.userservice.integration.dynamics.response;

import com.tezza.userservice.dto.CollateralDTO;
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
import java.util.ArrayList;
import java.util.List;

@Component
public class CollateralResponseBuilder {
    private static final Logger log = LoggerFactory.getLogger(CollateralResponseBuilder.class);

    public List<CollateralDTO> parse(String soapResponse, String codeUnit) {
        List<CollateralDTO> collaterals = new ArrayList<>();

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
                    return collaterals; // return empty list
                }

                // Split payload into records by '|', but be aware that curly braces might be inside a record
                List<String> records = new ArrayList<>();
                int braceIdx;
                while ((braceIdx = payload.indexOf('}')) != -1) {
                    int leftBraceIdx = payload.lastIndexOf('{', braceIdx);
                    if (leftBraceIdx == -1) break; // malformed, just break

                    // Get the record up to the closing brace
                    String record = payload.substring(0, braceIdx + 1);
                    records.add(record);

                    // Move the payload cursor forward
                    payload = payload.substring(braceIdx + 1);
                    // If a pipe immediately follows, trim it
                    if (payload.startsWith("|")) {
                        payload = payload.substring(1);
                    }
                }
                // Any remaining part is also a record
                if (!payload.trim().isEmpty()) {
                    records.add(payload.trim());
                }

                // Now parse each record, stripping trailing {…} before parsing
                for (String record : records) {
                    if (record == null || record.trim().isEmpty()) continue;
                    // Remove trailing curly braces if present
                    String curlyContent = null;
                    if (record.matches(".*\\{.*\\}$")) {
                        int left = record.lastIndexOf('{');
                        int right = record.lastIndexOf('}');
                        if (left != -1 && right > left) {
                            curlyContent = record.substring(left + 1, right).trim();
                            record = record.substring(0, left).trim();
                        }
                    }
                    CollateralDTO dto = parseKeyValueFormat(record);
                    // Optionally, set curlyContent or a flag in dto here
                    if (dto != null) {
                        // Example: dto.setNewRecord(curlyContent != null);
                        // Example: dto.setCurlyContent(curlyContent);
                        collaterals.add(dto);
                    }
                }
            }
        } catch (Exception e) {
            log.debug("Error parsing SOAP response: {}", e.getMessage());
            throw new RuntimeException("Error parsing SOAP response: " + e.getMessage(), e);
        }

        return collaterals;
    }

    private CollateralDTO parseKeyValueFormat(String record) {
        CollateralDTO dto = new CollateralDTO();
        // Split on either '|' or ','
        String[] keyValuePairs = record.split("[|,]");
        for (String pair : keyValuePairs) {
            String[] kv = pair.split(":", 2);
            if (kv.length != 2) continue;

            String key = kv[0].trim().toLowerCase();
            String value = kv[1].trim();

            switch (key) {
                case "collatrealno":
                    dto.setCollateralNumber(value);
                    break;
                case "collateral type":
                    dto.setCollateralType(value);
                    break;
                case "status":
                    dto.setStatus(value);
                    break;
                case "location":
                    dto.setLocation(value);
                    break;
                default:
                    log.debug("Unknown key {} with value {}", key, value);
            }
        }
        return dto;
    }
}
