package com.mwananchigo.dispatcher.integration.mpesa.request;

import com.mwananchigo.dispatcher.dto.C2BTransactionDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.C2BRequestDTO;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.util.DateParser;
import com.mwananchigo.dispatcher.shared.util.PasswordEncryptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class C2BRequestBuilder {
    private final Logger log = LoggerFactory.getLogger(C2BRequestBuilder.class);

    @Value("${mpesa.c2b.shortCode}")
    private String shortCode;

    @Value("${mpesa.c2b.result.url}")
    private String resultUrl;

    private PasswordEncryptor passwordEncryptor;

    public C2BRequestBuilder(PasswordEncryptor passwordEncryptor) {
        this.passwordEncryptor = passwordEncryptor;
    }

    public C2BRequestDTO build(C2BTransactionDTO c2BTransactionDTO) {
        log.info("Building C2B transaction request for phone number: {}", c2BTransactionDTO.getMsisdn());

        String timestamp = DateParser.generateTimestamp();
        String password = passwordEncryptor.generateC2BPassword(shortCode, timestamp);

        validateTransactionFields(c2BTransactionDTO, password);

        C2BRequestDTO c2BRequestDTO = new C2BRequestDTO();

        c2BRequestDTO.setBusinessShortCode(shortCode);
        c2BRequestDTO.setPassword(password);
        c2BRequestDTO.setTimestamp(timestamp);
        c2BRequestDTO.setTransactionType(Constants.MPESA_C2B_COMMAND_ID);
        //c2BRequestDTO.setAmount("10");
        c2BRequestDTO.setAmount(c2BTransactionDTO.getAmount().toString());
        c2BRequestDTO.setPartyA(c2BTransactionDTO.getMsisdn());
        c2BRequestDTO.setPartyB(shortCode);
        c2BRequestDTO.setPhoneNumber(c2BTransactionDTO.getMsisdn());
        c2BRequestDTO.setCallBackURL(resultUrl);
        c2BRequestDTO.setAccountReference(c2BTransactionDTO.getTransactionReference());
        c2BRequestDTO.setTransactionDesc(Constants.MPESA_C2B_REMARKS);

        log.info("Generated C2B transaction payload: {}", c2BRequestDTO.toString());

        return c2BRequestDTO;
    }

    public void validateTransactionFields(C2BTransactionDTO c2BTransactionDTO, String password) {
        if (c2BTransactionDTO == null) {
            log.error("c2BTransactionDTO is null");
            throw new IllegalArgumentException("Transaction details cannot be null");
        }

        if(c2BTransactionDTO.getTransactionReference() == null || c2BTransactionDTO.getTransactionReference().isEmpty()) {
            log.error("TransactionReference is null or empty");
            throw new IllegalStateException("TransactionReference is null or empty.");
        }

        if (c2BTransactionDTO.getAmount() == null || c2BTransactionDTO.getAmount().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            log.error("Amount is null or less than or equal to zero");
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (c2BTransactionDTO.getBusinessReferenceNumber() == null || c2BTransactionDTO.getBusinessReferenceNumber().isEmpty()) {
            log.error("BusinessReferenceNumber is null or empty");
            throw new IllegalArgumentException("BusinessReferenceNumber cannot be null or empty");
        }

        if (c2BTransactionDTO.getMsisdn() == null || c2BTransactionDTO.getMsisdn().isEmpty()) {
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
