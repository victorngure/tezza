package com.mwananchigo.dispatcher.service;

import com.mwananchigo.dispatcher.integration.mpesa.dto.RegisterUrlDTO;
import com.mwananchigo.dispatcher.integration.mpesa.network.MpesaRestClient;
import com.mwananchigo.dispatcher.integration.mpesa.request.RegisterUrlRequestBuilder;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class RegisterUrlService {
    private final Logger log = LoggerFactory.getLogger(RegisterUrlService.class);

    private final MpesaRestClient mpesaRestClient;
    private final RegisterUrlRequestBuilder registerUrlRequestBuilder;

    public  RegisterUrlService(
            MpesaRestClient mpesaRestClient,
            RegisterUrlRequestBuilder registerUrlRequestBuilder) {
        this.mpesaRestClient = mpesaRestClient;
        this.registerUrlRequestBuilder = registerUrlRequestBuilder;
    }

    public String registerUrls() {
        log.info("Registering urls");

        RegisterUrlDTO requestBody = registerUrlRequestBuilder.build();
        ResponseEntity<?> response = mpesaRestClient.sendPostRequest(requestBody, Constants.MPESA_REGISTER_URL);
        log.debug("Received response from mpesa: {}", response);

        return response.getBody().toString();
    }
}
