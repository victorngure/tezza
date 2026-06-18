package com.mwananchigo.dispatcher.integration.dynamics.network;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class DynamicsRestClient {
    private static final Logger log = LoggerFactory.getLogger(DynamicsRestClient.class);

    @Value("${dynamics.code.unit}")
    private String codeUnit;

    @Value("${dynamics.username}")
    private String username;

    @Value("${dynamics.password}")
    private String password;

    @Value("${dynamics.endpoint}")
    private String endpoint;

    @Autowired
    private RestTemplate restTemplate;

    public ResponseEntity<?> sendRequest(String soapRequest, String methodName) {
        log.debug("Sending request to endpoint: {}", endpoint);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", codeUnit + ":" + methodName);

        String auth = username + ":" + password;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
        String authHeader = "Basic " + encodedAuth;

        headers.add(HttpHeaders.AUTHORIZATION, authHeader);

        try {
            HttpEntity<String> request = new HttpEntity<>(soapRequest, headers);
            log.debug("Request headers: {}", headers);

            ResponseEntity<?> response = restTemplate.exchange(endpoint, HttpMethod.POST, request, String.class);
            log.debug("Received response: {}", response.getBody());

            return response;
        } catch (Exception e) {
            log.error("Error sending request to Dynamics: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error sending request to Dynamics: " + e.getMessage());
        }
    }
}
