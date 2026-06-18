package com.mwananchigo.dispatcher.integration.mpesa.network;

import com.mwananchigo.dispatcher.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;
import java.util.Map;

@Component
public class MpesaRestClient {
    private static final Logger log = LoggerFactory.getLogger(MpesaRestClient.class);

    @Value("${mpesa.base.url}")
    private String baseUrl;

    @Value("${mpesa.b2c.consumer.key}")
    private String b2cConsumerKey;

    @Value("${mpesa.b2c.consumer.secret}")
    private String b2cConsumerSecret;

    @Value("${mpesa.c2b.consumer.key}")
    private String c2bConsumerKey;

    @Value("${mpesa.c2b.consumer.secret}")
    private String c2bConsumerSecret;

    @Autowired
    private RestTemplate restTemplate;

    private String getAccessToken(String endpoint) {
        log.info("getting access token from mpesa");

        String url = baseUrl + Constants.MPESA_AUTH_ENDPOINT;
        String consumerKey;
        String consumerSecret;

        if (Constants.MPESA_B2C_ENDPOINT.equals(endpoint)) {
            consumerKey = b2cConsumerKey;
            consumerSecret = b2cConsumerSecret;
        } else {
            consumerKey = c2bConsumerKey;
            consumerSecret = c2bConsumerSecret;
        }

        String basic = Base64.getEncoder().encodeToString((consumerKey + ":" + consumerSecret).getBytes());

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(basic);

        ResponseEntity<Map> response = new RestTemplate().exchange(url, HttpMethod.GET, new HttpEntity<>(headers), Map.class);

        if(!response.getStatusCode().is2xxSuccessful()) {
            log.error("Failed to get access token from mpesa: {}", response.getBody());
            throw new RuntimeException("Failed to get access token from mpesa");
        }

        log.info("Successfully received access token from mpesa");
        return (String) response.getBody().get("access_token");
    }

    public ResponseEntity<?> sendPostRequest(Object payload, String endpoint) {
        log.debug("Sending request to URL: {}", endpoint);

        try {
            String url = baseUrl + endpoint;
            String token = getAccessToken(endpoint);

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(token);
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<?> request = new HttpEntity<>(payload, headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, request, String.class);

            log.debug("Received response: {}", response.getBody());

            return response;
        } catch (Exception e) {
            log.error("Error sending request to Mpesa: {}", e.getMessage());
            return ResponseEntity.status(500).body("Error sending request to Mpesa: " + e.getMessage());
        }
    }
}
