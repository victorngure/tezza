package com.mwananchigo.dispatcher.integration.mpesa.request;

import com.mwananchigo.dispatcher.controller.B2CTransactionController;
import com.mwananchigo.dispatcher.dto.B2CTransactionDTO;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.util.PasswordEncryptor;
import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CRequestDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class B2CRequestBuilder {
    private final Logger log = LoggerFactory.getLogger(B2CTransactionController.class);

    @Value("${mpesa.b2c.initiator.name}")
    private String initiatorName;

    @Value("${mpesa.b2c.shortCode}")
    private String shortCode;

    @Value("${mpesa.b2c.queue.timeout.url}")
    private String timeoutUrl;

    @Value("${mpesa.b2c.result.url}")
    private String resultUrl;

    @Value("${mpesa.b2c.security.credential}")
    private String securityCredential;

    private PasswordEncryptor passwordEncryptor;

    public B2CRequestBuilder(PasswordEncryptor passwordEncryptor) {
        this.passwordEncryptor = passwordEncryptor;
    }

    public B2CRequestDTO build(B2CTransactionDTO b2cTransactionDTO) {
        log.info("Building B2C transaction request for phone number: {}", b2cTransactionDTO.getMsisdn());
        //String password = passwordEncryptor.encrypt();
        validateTransactionFields(b2cTransactionDTO, securityCredential);

        B2CRequestDTO dto = new B2CRequestDTO();

        dto.setOriginatorConversationID(b2cTransactionDTO.getOriginatorConversationId());
        dto.setInitiatorName(initiatorName);
        dto.setSecurityCredential(securityCredential);
        dto.setCommandID(Constants.MPESA_B2C_COMMAND_ID);
        dto.setPartyA(shortCode);
        dto.setAmount(b2cTransactionDTO.getAmount().toString());
        //dto.setAmount("10");
        dto.setPartyB(b2cTransactionDTO.getMsisdn());
        dto.setRemarks(Constants.MPESA_B2C_REMARKS);
        dto.setQueueTimeOutURL(timeoutUrl);
        dto.setResultURL(resultUrl);
        dto.setOccasion(null);

        log.info("Generated B2C transaction payload: {}", dto.toString());

        return dto;
    }

    public void validateTransactionFields(B2CTransactionDTO b2cTransactionDTO, String password) {
        if (b2cTransactionDTO == null) {
            log.error("B2CTransactionDTO is null");
            throw new IllegalArgumentException("Transaction details cannot be null");
        }

        if(b2cTransactionDTO.getOriginatorConversationId() == null || b2cTransactionDTO.getOriginatorConversationId().isEmpty()) {
            log.error("OriginatorConversationID is null or empty");
            throw new IllegalStateException("OriginatorConversationID is null or empty.");
        }

        if(password == null || password.isEmpty()) {
            log.error("Password is null or empty");
            throw new IllegalStateException("Password is null or empty.");
        }

        if(initiatorName == null || initiatorName.isEmpty()) {
            log.error("Initiator name is not configured.");
            throw new IllegalStateException("Initiator name is not configured.");
        }

        if (b2cTransactionDTO.getAmount() == null || b2cTransactionDTO.getAmount().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            log.error("Amount is null or less than or equal to zero");
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (b2cTransactionDTO.getBusinessReferenceNumber() == null || b2cTransactionDTO.getBusinessReferenceNumber().isEmpty()) {
            log.error("BusinessReferenceNumber is null or empty");
            throw new IllegalArgumentException("BusinessReferenceNumber cannot be null or empty");
        }

        if (b2cTransactionDTO.getMsisdn() == null || b2cTransactionDTO.getMsisdn().isEmpty()) {
            log.error("MSISDN is null or empty");
            throw new IllegalArgumentException("MSISDN cannot be null or empty");
        }

        if(shortCode == null || shortCode.isEmpty()) {
            log.error("shortCode is not configured.");
            throw new IllegalStateException("shortCode is not configured.");
        }

        if(resultUrl == null || resultUrl.isEmpty()) {
            log.error("resultUrl is not configured.");
            throw new IllegalStateException("resultUrl is not configured.");
        }
    }

}
