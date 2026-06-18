package com.tezza.userservice.service;

import com.tezza.userservice.dao.RevokedTokenDao;
import com.tezza.userservice.model.RevokedToken;
import com.tezza.userservice.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class TokenRevocationService {
    private static final Logger log = LoggerFactory.getLogger(TokenRevocationService.class);

    private final JwtUtil jwtUtil;
    private final RevokedTokenDao revokedTokenDao;

    public TokenRevocationService(JwtUtil jwtUtil, RevokedTokenDao revokedTokenDao) {
        this.jwtUtil = jwtUtil;
        this.revokedTokenDao = revokedTokenDao;
    }

    @Transactional
    public void revokeToken(String token) {
        String jti = jwtUtil.extractJti(token);
        if (jti == null || jti.isBlank()) {
            return;
        }

        if (revokedTokenDao.existsByJti(jti)) {
            return;
        }

        Long userId = jwtUtil.getUserIdFromToken(token);
        Date expiresAt = jwtUtil.extractExpiration(token);
        RevokedToken revokedToken = new RevokedToken(jti, userId, expiresAt, new Date());
        revokedTokenDao.save(revokedToken);
    }

    public boolean isTokenRevoked(String token) {
        String jti = jwtUtil.extractJti(token);
        log.info("JTI token extracted from JWT");

        if (jti == null || jti.isBlank()) {
            return false;
        }
        return revokedTokenDao.existsByJti(jti);
    }

    @Transactional
    public void purgeExpiredRevokedTokens() {
        Date now = new Date();
        revokedTokenDao.deleteByExpiresAtBefore(now);
        log.debug("Purged expired revoked tokens at {}", now);
    }
}
