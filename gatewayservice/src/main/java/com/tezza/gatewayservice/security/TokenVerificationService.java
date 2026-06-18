package com.tezza.gatewayservice.security;

import com.tezza.gatewayservice.saga.userservice.dto.TokenIntrospectionDTO;
import com.tezza.gatewayservice.saga.userservice.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TokenVerificationService {
    private static final Logger log = LoggerFactory.getLogger(TokenVerificationService.class);

    private final JwtUtil jwtUtil;
    private final AuthService authService;

    public TokenVerificationService(JwtUtil jwtUtil, AuthService authService) {
        this.jwtUtil = jwtUtil;
        this.authService = authService;
    }

    public TokenVerificationResult verify(String token) {
        try {
            TokenIntrospectionDTO introspection = authService.introspectToken(token);

            boolean revoked = Boolean.TRUE.equals(introspection.getRevoked());
            boolean tokenVersionValid = isTokenVersionValid(token, introspection.getCurrentTokenVersion());

            return new TokenVerificationResult(revoked, tokenVersionValid);
        } catch (Exception e) {
            log.warn("Token verification failed: {}", e.getMessage());
            return new TokenVerificationResult(true, false);
        }
    }

    private boolean isTokenVersionValid(String token, Integer currentTokenVersion) {
        Integer tokenVersion = jwtUtil.getTokenVersionFromToken(token);
        if (tokenVersion == null || currentTokenVersion == null) {
            return false;
        }
        return tokenVersion.equals(currentTokenVersion);
    }
}
