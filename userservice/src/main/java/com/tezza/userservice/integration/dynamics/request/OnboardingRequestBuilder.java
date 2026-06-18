package com.tezza.userservice.integration.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class OnboardingRequestBuilder {
    public String build(String nationalId) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                    "<soapenv:Header/>" +
                    "<soapenv:Body>" +
                        "<sul:KYCREQUEST>" +
                            "<sul:customeridnumber>" + nationalId + "</sul:customeridnumber>" +
                        "</sul:KYCREQUEST>" +
                    "</soapenv:Body>" +
                "</soapenv:Envelope>";
    }
}
