package com.tezza.gatewayservice.saga.ussdservice.controller;

import com.tezza.gatewayservice.saga.ussdservice.service.UssdEntryPointService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/ussd")
@Tag(name = "USSD Controller", description = "USSD operations")
public class UssdController {
    private static final Logger logger = LoggerFactory.getLogger(UssdController.class);

    private final UssdEntryPointService ussdService;
    public static final String WELCOME_MESSAGE = "CON Welcome to MwananchiGo.";

    public UssdController(UssdEntryPointService ussdService) {
        this.ussdService = ussdService;
    }

    @PostMapping("/test")
    public String save() {
        return WELCOME_MESSAGE;
    }


    //@PostMapping(value = "/test", consumes = { MediaType.APPLICATION_FORM_URLENCODED_VALUE })
    @PostMapping(value = "", consumes = { MediaType.APPLICATION_FORM_URLENCODED_VALUE })
    public String save(InputStream rawStream) throws IOException {
        // 1. Read the raw body (which we now know works!)
        String body = new String(rawStream.readAllBytes(), StandardCharsets.UTF_8);
        logger.info("Raw Body received: {}", body);

        // 2. Manually parse the URL-encoded string into a Map
        Map<String, String> params = Arrays.stream(body.split("&"))
                .map(s -> s.split("=", 2))
                .collect(Collectors.toMap(
                        arr -> decode(arr[0]),
                        arr -> arr.length > 1 ? decode(arr[1]) : ""
                ));

        // 3. Access your variables
        String msisdn = params.get("MSISDN");
        String accessPoint = params.get("accessPoint");
        String input = params.get("input");
        String expiryPeriod = params.get("expiryPeriod");
        String sessionId = params.get("sessionID");
        String token = params.get("token");

        //logger.info("Parsed USSD Data - MSISDN: {}, Input: {}", msisdn, input);

        //return WELCOME_MESSAGE;
        //String msisdn, String accessPoint, String input,String expiryPeriod,String sessionID,String token
        return ussdService.processUssd(msisdn,accessPoint, input,expiryPeriod,sessionId,token);
    }

    private String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }
}
