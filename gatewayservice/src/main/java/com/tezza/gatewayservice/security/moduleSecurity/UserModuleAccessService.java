package com.tezza.gatewayservice.security.moduleSecurity;

import com.tezza.gatewayservice.saga.userservice.dto.RoleModulePermissionDTO;
import com.tezza.gatewayservice.security.JwtUtil;
import com.tezza.gatewayservice.shared.exceptions.ForbiddenRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserModuleAccessService {
    private final Logger logger = LoggerFactory.getLogger(getClass());

    private final JwtUtil jwtUtil;

    public UserModuleAccessService(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    public boolean hasPermission(String module, String permission, String token) {
        logger.debug("Request to check if user has permission {}.{}", module, permission);

        RoleModulePermissionDTO permissionModel = jwtUtil.getPermissions(token);
        List<RoleModulePermissionDTO.PermissionsLiteDTO> rules = permissionModel.getPermissions();

        Optional<String> stringPermissions = rules.stream()
                .filter(rule -> rule.getModule().equalsIgnoreCase(module))
                .findFirst()
                .map(RoleModulePermissionDTO.PermissionsLiteDTO::getActions);

        if (stringPermissions.isPresent()) {
            String permissions = stringPermissions.orElse("");

            List<String> modulePermissions = Arrays.asList(permissions.toUpperCase().split(","));
            return modulePermissions.contains(permission.toUpperCase());
        }
        return false;
    }

    public String getModuleScope(String module, String token) {
        RoleModulePermissionDTO permissionModel = jwtUtil.getPermissions(token);

        return permissionModel.getPermissions().stream()
                .filter(rule -> rule.getModule().equalsIgnoreCase(module))
                .findFirst()
                .map(RoleModulePermissionDTO.PermissionsLiteDTO::getScope)
                .map(s -> s == null ? "" : s.trim().toUpperCase())
                .orElse("");
    }

    public String resolveEffectiveScope(String userScope, String[] allowedScopes) {
        Set<String> allowed = Arrays.stream(allowedScopes)
                .map(s -> s == null ? "" : s.trim().toUpperCase())
                .filter(s -> !s.isBlank())
                .collect(Collectors.toSet());

        if (allowed.isEmpty()) {
            return userScope == null ? "" : userScope.trim().toUpperCase();
        }

        String normalizedUserScope = userScope == null ? "" : userScope.trim().toUpperCase();

        if (normalizedUserScope.isBlank() || !allowed.contains(normalizedUserScope)) {
            throw new ForbiddenRequestException("Unauthorized operation.");
        }

        return normalizedUserScope;
    }
}
