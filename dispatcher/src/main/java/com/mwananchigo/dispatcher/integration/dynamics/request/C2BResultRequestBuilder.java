package com.mwananchigo.dispatcher.integration.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class C2BResultRequestBuilder {
    public String build(
            String mpesaReferenceNumber,
            String refNumber,
            String transactionDate,
            String description,
            String amount,
            String accountNumber,
            String paybillNumber) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                        "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                        "<soapenv:Header/>" +
                        "<soapenv:Body>" +
                            "<sul:InsertPaybill>" +
                                "<sul:refnumber>" + mpesaReferenceNumber + "</sul:refnumber>" +
                                "<sul:pdate>" + transactionDate + "</sul:pdate>" +
                                "<sul:descriptions>" + description + "</sul:descriptions>" +
                                "<sul:amount>" + amount + "</sul:amount>" +
                                "<sul:accountNumber>" + accountNumber + "</sul:accountNumber>" +
                                "<sul:transactionDate>" + transactionDate + "</sul:transactionDate>" +
                                "<sul:transactionDescription>" + description + "</sul:transactionDescription>" +
                                "<sul:paybillnumber>" + paybillNumber + "</sul:paybillnumber>" +
                                "<sul:referenceNumber>" + refNumber + "</sul:referenceNumber>" +
                                "<sul:tTIME>" + transactionDate + "</sul:tTIME>" +
                            "</sul:InsertPaybill>" +
                        "</soapenv:Body>" +
                        "</soapenv:Envelope>";
    }
}
