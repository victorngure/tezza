package com.mwananchigo.dispatcher.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.dispatcher.dto.LoanDisbursementClaimRequestDTO;
import com.mwananchigo.dispatcher.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class LoanApplicationClient {
    private static final Logger log = LoggerFactory.getLogger(LoanApplicationClient.class);

    @Value("${loan.service.url}")
    private String loanServiceUrl;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public LoanApplicationClient(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    public int claimForDisbursement(String loanReference, String claimId) {
        LoanDisbursementClaimRequestDTO request = new LoanDisbursementClaimRequestDTO(loanReference, claimId);

        ResponseEntity<GenericResponse> response = restTemplate.exchange(
                loanServiceUrl + "/api/loan-applications/claim-disbursement",
                HttpMethod.POST,
                new HttpEntity<>(request),
                GenericResponse.class
        );

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
            throw new IllegalStateException("Failed to claim loan application for disbursement.");
        }

        Object data = response.getBody().getData();
        Integer updatedRows = objectMapper.convertValue(data, Integer.class);
        return updatedRows == null ? 0 : updatedRows;
    }
}
