package com.mwananchigo.dispatcher.integration.mpesa.request;

import com.mwananchigo.dispatcher.integration.mpesa.dto.RegisterUrlDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RegisterUrlRequestBuilder {
    private final Logger log = LoggerFactory.getLogger(RegisterUrlRequestBuilder.class);

    @Value("${mpesa.c2b.shortCode}")
    private String shortCode;

    @Value("${mpesa.c2b.response.type}")
    private String responseType;

    @Value("${mpesa.c2b.confirmation.url}")
    private String confirmationURL;

    @Value("${mpesa.c2b.validation.url}")
    private String validationURL;

    public RegisterUrlDTO build() {
        log.debug("Building RegisterUrlDTO");

        RegisterUrlDTO  registerUrlDTO = new RegisterUrlDTO();

        registerUrlDTO.setShortCode(shortCode);
        registerUrlDTO.setResponseType(responseType);
        registerUrlDTO.setConfirmationURL(confirmationURL);
        registerUrlDTO.setValidationURL(validationURL);

        log.info("Generated RegisterUrlDTO: {}", registerUrlDTO);
        return registerUrlDTO;
    }
}
