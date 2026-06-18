package com.mwananchigo.productservice.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class ProductRequestBuilder {
    public String build() {
        return
            "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
            "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                "<soapenv:Header/>" +
                "<soapenv:Body>" +
                    "<sul:GetLoanProducttype/>" +
                "</soapenv:Body>" +
            "</soapenv:Envelope>";
    }
}