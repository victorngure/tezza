package com.mwananchigo.dispatcher.integration.mpesa.request;

import com.mwananchigo.dispatcher.integration.mpesa.dto.BalanceRequestDTO;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BalanceRequestBuilder {
    private final Logger log = LoggerFactory.getLogger(BalanceRequestBuilder.class);

    @Value("${mpesa.b2c.initiator.name}")
    private String initiatorName;

    @Value("${mpesa.b2c.shortCode}")
    private String shortCode;

    @Value("${mpesa.b2c.queue.timeout.url}")
    private String timeoutUrl;

    @Value("${mpesa.account.balance.result.url}")
    private String resultUrl;

    @Value("${mpesa.b2c.security.credential}")
    private String securityCredential;

    public BalanceRequestDTO build() {
        log.info("Building balance inquiry request");

        BalanceRequestDTO dto = new BalanceRequestDTO();

        dto.setInitiator(initiatorName);
        dto.setSecurityCredential(securityCredential);
        dto.setCommandID(Constants.MPESA_BALANCE_COMMAND_ID);
        dto.setPartyA(shortCode);
        dto.setIdentifierType(Constants.MPESA_BALANCE_IDENTIFIER_TYPE);
        dto.setRemarks(Constants.MPESA_BALANCE_REMARKS);
        dto.setQueueTimeOutURL(timeoutUrl);
        dto.setResultURL(resultUrl);

        log.info("Generated B2C transaction payload: {}", dto.toString());

        return dto;
    }
}
