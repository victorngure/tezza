package com.tezza.userservice.integration.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class LoanHistoryRequestBuilder {
    public String build(String nationalId) {
        return
            "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
            "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                "<soapenv:Header/>" +
                "<soapenv:Body>" +
                    "<sul:GetloanKYC>" +
                        "<sul:iDNumber>" + nationalId + "</sul:iDNumber>" +
                    "</sul:GetloanKYC>" +
                "</soapenv:Body>" +
            "</soapenv:Envelope>";
    }
}