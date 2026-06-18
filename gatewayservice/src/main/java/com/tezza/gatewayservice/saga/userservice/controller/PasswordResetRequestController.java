package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.PasswordResetRequestCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.PasswordResetRequestDTO;
import com.tezza.gatewayservice.saga.userservice.service.PasswordResetRequestService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/password-reset-requests")
public class PasswordResetRequestController {
    private final PasswordResetRequestService passwordResetRequestService;

    public PasswordResetRequestController(PasswordResetRequestService passwordResetRequestService) {
        this.passwordResetRequestService = passwordResetRequestService;
    }

    @PostMapping("")
    @ModulePermission(module = ApplicationModules.PASSWORD_RESET_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody PasswordResetRequestDTO dto) {
        GenericResponse response = passwordResetRequestService.save(dto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PASSWORD_RESET_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody PasswordResetRequestDTO dto) {
        GenericResponse response = passwordResetRequestService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("")
    @ModulePermission(module = ApplicationModules.PASSWORD_RESET_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(PasswordResetRequestCriteria criteria, @ParameterObject Pageable pageable) {
        GenericResponse response = passwordResetRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.PASSWORD_RESET_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(PasswordResetRequestCriteria criteria) {
        GenericResponse response = passwordResetRequestService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PASSWORD_RESET_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = passwordResetRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PASSWORD_RESET_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = passwordResetRequestService.delete(id);
        return ResponseEntity.ok(response);
    }
}
