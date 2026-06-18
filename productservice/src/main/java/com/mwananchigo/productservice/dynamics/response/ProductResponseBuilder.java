package com.mwananchigo.productservice.dynamics.response;

import com.mwananchigo.productservice.dto.ProductDTO;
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
public class ProductResponseBuilder {
    private static final Logger log = LoggerFactory.getLogger(ProductResponseBuilder.class);

    public List<ProductDTO> parse(String soapResponse, String codeUnit) {
        List<ProductDTO> products = new ArrayList<>();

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

                // Each product ends with {}
                String[] productRecords = returnValue.split("\\{}");

                for (String record : productRecords) {
                    if (record == null || record.trim().isEmpty()) continue;

                    ProductDTO dto = parseKeyValueFormat(record);
                    if (dto != null) {
                        products.add(dto);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error parsing SOAP response: {}", e.getMessage(), e);
            throw new RuntimeException("Error parsing SOAP response: " + e.getMessage(), e);
        }

        return products;
    }

    private ProductDTO parseKeyValueFormat(String record) {
        ProductDTO dto = new ProductDTO();
        // FIXED: Split only by pipe |, not comma
        String[] keyValuePairs = record.split("\\|");

        for (String pair : keyValuePairs) {
            String[] kv = pair.split(":", 2);
            if (kv.length != 2) continue;

            String key = kv[0].trim().toLowerCase();
            String value = kv[1].trim();

            try {
                switch (key) {
                    case "productcode":
                        dto.setProductCode(value);
                        break;
                    case "product description":
                        dto.setProductName(value);
                        break;
                    case "installments":
                        dto.setInstallments(Integer.parseInt(value));
                        break;
                    case "minimum amount":
                        dto.setMinimumAmount(parseBigDecimal(value));
                        break;
                    case "maximum amount":
                        dto.setMaximumAmount(parseBigDecimal(value));
                        break;
                    case "interest":
                        dto.setInterestRate(parseBigDecimal(value));
                        break;
                    case "status":
                        dto.setExternalStatus(value);
                        break;
                    case "penalty percentage":
                        dto.setPenaltyRate(parseBigDecimal(value));
                        break;
                    case "minimum tenure":
                        dto.setMinimumTenure(Integer.parseInt(value));
                        break;
                    case "maximum tenure":
                        dto.setMaximumTenure(Integer.parseInt(value));
                        break;
                    case "repayment frequency":
                        dto.setRepaymentFrequency(value);
                        break;
                    case "interest calc. method":
                        dto.setInterestCalculationMethod(value);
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