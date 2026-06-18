package com.mwananchigo.loanservice.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class LoanDetailsRequestBuilder {
    public String build(String loanReferenceNumber) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                        "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                        "<soapenv:Header/>" +
                        "<soapenv:Body>" +
                            "<sul:GetloanKYCAfterPosting>" +
                                "<sul:iDNumber>" + loanReferenceNumber + "</sul:iDNumber>" +
                            "</sul:GetloanKYCAfterPosting>" +
                        "</soapenv:Body>" +
                        "</soapenv:Envelope>";
    }
}
