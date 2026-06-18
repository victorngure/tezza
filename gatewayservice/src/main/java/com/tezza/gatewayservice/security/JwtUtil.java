package com.tezza.gatewayservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.saga.userservice.dto.RoleModulePermissionDTO;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, userDetails.getUsername());
    }

    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expiration * 1000))
                .signWith(getSigningKey())
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception e) {
            throw new BadRequestException("Invalid or malformed JWT token: " + e.getMessage());
        }
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        try {
            final String username = extractUsername(token);
            return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
        } catch (Exception e) {
            throw new BadRequestException("Invalid or expired JWT token: " + e.getMessage());
        }
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public RoleModulePermissionDTO getPermissions(String token) {
        Claims claims = extractAllClaims(token);
        ObjectMapper mapper = new ObjectMapper();

        LinkedHashMap<String, Object> accessRules = (LinkedHashMap<String, Object>) claims.get("accessRules");

        if (accessRules == null) {
            return new RoleModulePermissionDTO();
        }

        RoleModulePermissionDTO permissionModel = mapper.convertValue(accessRules, RoleModulePermissionDTO.class);
        return permissionModel != null ? permissionModel : new RoleModulePermissionDTO();
    }

    public Integer getTokenVersionFromToken(String token) {
        Claims claims = extractAllClaims(token);
        Object tokenVersion = claims.get("tokenVersion");
        if (tokenVersion instanceof Number) {
            return ((Number) tokenVersion).intValue();
        } else if (tokenVersion != null) {
            try {
                return Integer.parseInt(tokenVersion.toString());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    public String getTokenType(String token) {
        Claims claims = extractAllClaims(token);
        Object tokenType = claims.get("tokenType");
        return tokenType == null ? "ACCESS" : tokenType.toString();
    }
}
