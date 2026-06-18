package com.tezza.userservice.integration.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class CollateralRequestBuilder {
    public String build(String nationalId) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                    "<soapenv:Header/>" +
                    "<soapenv:Body>" +
                        "<sul:Getloancollateral>" +
                            "<sul:iDNumber>" + nationalId + "</sul:iDNumber>" +
                        "</sul:Getloancollateral>" +
                    "</soapenv:Body>" +
                "</soapenv:Envelope>";
    }
}
