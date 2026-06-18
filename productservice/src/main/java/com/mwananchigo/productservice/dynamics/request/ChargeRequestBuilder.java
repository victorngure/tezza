package com.mwananchigo.productservice.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class ChargeRequestBuilder {

    public String build(String pcode) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                        "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                        "<soapenv:Header/>" +
                        "<soapenv:Body>" +
                            "<sul:GetLoanTypeCharges>" +
                                "<sul:pcode>" + pcode + "</sul:pcode>" +
                            "</sul:GetLoanTypeCharges>" +
                        "</soapenv:Body>" +
                "</soapenv:Envelope>";
    }
}
