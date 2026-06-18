package com.mwananchigo.loanservice.dynamics.request;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class LoanTopupRequestBuilder {
    public String build(String memberNo, BigDecimal amount, String productType, Integer loanTerms, String loanNumber, String previousLoanNumber) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                        "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                        "<soapenv:Header/>" +
                        "<soapenv:Body>" +
                            "<sul:LoanApplnTopUp>" +
                                "<sul:memberNo>" + memberNo + "</sul:memberNo>" +
                                "<sul:amount>" + amount + "</sul:amount>" +
                                "<sul:producttypes>" + productType + "</sul:producttypes>" +
                                "<sul:loanTerms>" + loanTerms + "</sul:loanTerms>" +
                                "<sul:loanNumber>" + loanNumber + "</sul:loanNumber>" +
                                "<sul:loanTopUp>" + previousLoanNumber + "</sul:loanTopUp>" +
                            "</sul:LoanApplnTopUp>" +
                        "</soapenv:Body>" +
                        "</soapenv:Envelope>";
    }
}
