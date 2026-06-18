package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.controller.MetabaseController;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MetabaseDTO;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Map;

@Service
public class MetabaseService {
    private final Logger log = LoggerFactory.getLogger(MetabaseController.class);

    @Value("${metabase.url}")
    private String metabaseUrl;

    @Value("${metabase.dashboard}")
    private long metabaseDashboardId;

    @Value("${metabase.token}")
    private String metabaseToken;

    public MetabaseDTO getToken() {
        log.info("Generating metabase token");

        Map<String, Object> payload = Map.of(
                "resource", Map.of("dashboard", metabaseDashboardId),
                "params", Map.of(),
                "exp", Instant.now().plusSeconds(10 * 60).getEpochSecond()
        );

        SecretKey key = Keys.hmacShaKeyFor(metabaseToken.getBytes(StandardCharsets.UTF_8));

        String token = Jwts.builder()
                .claims(payload)
                .signWith(key, Jwts.SIG.HS256)
                .compact();

        String iframeUrl = metabaseUrl + "/embed/dashboard/" + token + "#theme=night&bordered=true&titled=false";

        MetabaseDTO metabaseDTO = new MetabaseDTO();
        metabaseDTO.setIframeUrl(iframeUrl);


        return metabaseDTO;
    }
}
