package com.mwananchigo.dispatcher.integration.dynamics.request;

import com.mwananchigo.dispatcher.shared.constants.Constants;
import org.springframework.stereotype.Component;

@Component
public class B2CResultRequestBuilder {
    public String build(String loanNumber, String transactionId, String status) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                        "xmlns:sul=\"urn:microsoft-dynamics-schemas/codeunit/suluhumobileSolution\">" +
                        "<soapenv:Header/>" +
                        "<soapenv:Body>" +
                            "<sul:UpdateB2CPAYBILL>" +
                                "<sul:loannumber>" + loanNumber + "</sul:loannumber>" +
                                "<sul:mpesaref>" + transactionId + "</sul:mpesaref>" +
                                "<sul:status>" +(Constants.SUCCESS.equals(status) ? "1" : "2") + "</sul:status>" +
                            "</sul:UpdateB2CPAYBILL>" +
                        "</soapenv:Body>" +
                "</soapenv:Envelope>";
    }
}
