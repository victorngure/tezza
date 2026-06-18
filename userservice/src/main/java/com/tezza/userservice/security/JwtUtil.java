package com.tezza.userservice.security;

import com.tezza.userservice.dto.RoleModulePermissionDTO;
import com.tezza.userservice.model.User;
import com.tezza.userservice.service.AccessRuleService;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    private final AccessRuleService accessRuleService;

    public JwtUtil(AccessRuleService accessRuleService) {
        this.accessRuleService = accessRuleService;
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(User user) {
        validateUserForToken(user);

        RoleModulePermissionDTO roleModulePermissionDTO = accessRuleService.loadRolePermissions(user.getRole().getId());

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("fullNames", user.getFullNames());
        claims.put("tokenVersion", user.getTokenVersion() == null ? 0 : user.getTokenVersion());
        claims.put("accessRules", roleModulePermissionDTO);
        claims.put(Constants.TOKEN_TYPE, Constants.TOKEN_TYPE_ACCESS);

        return createToken(claims, user.getUsername(), expiration);
    }

    public String generateRestrictedToken(User user) {
        validateUserForToken(user);

        RoleModulePermissionDTO roleModulePermissionDTO = new RoleModulePermissionDTO();
        RoleModulePermissionDTO.PermissionsLiteDTO permissionsLiteDTO = new RoleModulePermissionDTO.PermissionsLiteDTO();

        permissionsLiteDTO.setModule(Constants.USER_MODULE);
        permissionsLiteDTO.setActions(Constants.UPDATE_PASSWORD);
        permissionsLiteDTO.setScope(Constants.OWN_SCOPE);

        roleModulePermissionDTO.setPermissions(List.of(permissionsLiteDTO));

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("tokenVersion", user.getTokenVersion() == null ? 0 : user.getTokenVersion());
        claims.put("accessRules", roleModulePermissionDTO);
        claims.put(Constants.TOKEN_TYPE, Constants.TOKEN_TYPE_ACCESS);

        return createToken(claims, user.getUsername(), expiration);
    }

    public String generateTotpChallengeToken(User user) {
        validateUserForToken(user);

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put(Constants.TOKEN_TYPE, Constants.TOKEN_TYPE_TOTP_CHALLENGE);

        return createToken(claims, user.getUsername(), Math.min(expiration, 300L));
    }

    private void validateUserForToken(User user) {
        if (user == null || user.getRole() == null || user.getRole().getId() == null) {
            throw new BadRequestException("Invalid user details.");
        }
    }

    private String createToken(Map<String, Object> claims, String subject, Long tokenExpirationSeconds) {
        return Jwts.builder()
                .claims(claims)
                .id(UUID.randomUUID().toString())
                .subject(subject)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + tokenExpirationSeconds * 1000))
                .signWith(getSigningKey())
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public String extractJti(String token) {
        return extractClaim(token, Claims::getId);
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

    public Long getUserIdFromToken(String token) {
        Claims claims = extractAllClaims(token);
        Object userId = claims.get("userId");
        if (userId instanceof Number) {
            return ((Number) userId).longValue();
        } else if (userId != null) {
            try {
                return Long.parseLong(userId.toString());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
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
        Object tokenType = claims.get(Constants.TOKEN_TYPE);
        return tokenType == null ? Constants.TOKEN_TYPE_ACCESS : tokenType.toString();
    }

}
