package com.mwananchigo.loanservice.shared.util;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RetrieveToken {
    private static final Logger log = LoggerFactory.getLogger(RetrieveToken.class);

    public static String getToken(HttpServletRequest request) {
        log.info("Getting token from request");

        try {
            String authHeader = request.getHeader("Authorization");

            String token = null;

            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                token = authHeader.substring(7);
            }
            return token;
        } catch (NullPointerException e) {
            log.error("Error extracting token: {}", e.getMessage());
            return null;
        }
    }
}
