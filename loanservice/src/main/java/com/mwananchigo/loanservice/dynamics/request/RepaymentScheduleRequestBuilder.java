package com.mwananchigo.loanservice.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class RepaymentScheduleRequestBuilder {
    public String build(String loanReferenceNumber) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                        "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                        "<soapenv:Header/>" +
                        "<soapenv:Body>" +
                            "<sul:GetloanKYCLoanSchedule>" +
                                "<sul:iDNumber>" + loanReferenceNumber + "</sul:iDNumber>" +
                            "</sul:GetloanKYCLoanSchedule>" +
                        "</soapenv:Body>" +
                        "</soapenv:Envelope>";
    }
}
