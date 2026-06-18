package com.mwananchigo.dispatcher.integration.dynamics.request;

import org.springframework.stereotype.Component;

@Component
public class B2CDisbursementRequestBuilder {
    public String build(String date) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                        "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                        "<soapenv:Header/>" +
                        "<soapenv:Body>" +
                            "<sul:B2CPAYBILL>" +
                                "<sul:pdate>" + date + "</sul:pdate>" +
                            "</sul:B2CPAYBILL>" +
                        "</soapenv:Body>" +
                        "</soapenv:Envelope>";
    }
}
