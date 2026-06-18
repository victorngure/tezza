package com.tezza.userservice.integration.dynamics.response;

import com.tezza.userservice.dto.UserDTO;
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

@Component
public class OnboardingResponseBuilder {
    private static final Logger log = LoggerFactory.getLogger(OnboardingResponseBuilder.class);

    public UserDTO parseResponse(String soapResponse, String codeUnit) {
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

                // Detect and remove trailing {} or {something}
                boolean isNewRecord = false;
                String curlyContent = null;
                if (payload.matches(".*\\{.*\\}$")) {
                    isNewRecord = true;
                    int left = payload.lastIndexOf('{');
                    int right = payload.lastIndexOf('}');
                    if (left != -1 && right > left) {
                        curlyContent = payload.substring(left + 1, right).trim();
                        payload = payload.substring(0, left).trim();
                    }
                }

                UserDTO user = new UserDTO();
                // Optionally, add to your UserDTO:
                // user.setNewRecord(isNewRecord);
                // user.setCurlyContent(curlyContent);

                if (payload.contains(":")) {
                    parseKeyValueFormat(payload, user);
                } else {
                    parsePositionalFormat(payload, user);
                }
                return user;
            }
        } catch (Exception e) {
            log.debug("Error parsing SOAP response: {}", e.getMessage());
            throw new RuntimeException("Error parsing SOAP response: " + e.getMessage(), e);
        }

        return null;
    }

    private void parseKeyValueFormat(String returnValue, UserDTO user) {
        String[] parts = returnValue.split("\\|");

        for (String part : parts) {
            String[] keyValue = part.split(":", 2);
            if (keyValue.length == 2) {
                String key = keyValue[0].trim().toLowerCase();
                String value = keyValue[1].trim();

                switch (key) {
                    case "custno":
                        user.setExternalUserId(value);
                        break;
                    case "custname":
                        user.setFullNames(value);
                        break;
                    case "phone":
                        user.setPhoneNumber(value);
                        break;
                    case "status":
                        user.setExternalStatus(value);
                        break;
                    case "custid":
                        user.setNationalId(value);
                        break;
                    case "branch name":
                        user.setBranch(value);
                        break;
                    case "gender":
                        break;
                }
            }
        }
    }

    private void parsePositionalFormat(String returnValue, UserDTO user) {
        String[] parts = returnValue.split("\\|");
        user.setExternalUserId(parts.length > 0 ? parts[0].trim() : null);
        user.setFullNames(parts.length > 1 ? parts[1].trim() : null);
        user.setPhoneNumber(parts.length > 2 ? parts[2].trim() : null);
        user.setExternalStatus(parts.length > 4 ? parts[4].trim() : null);
        user.setNationalId(parts.length > 5 ? parts[5].trim() : null);
    }
}