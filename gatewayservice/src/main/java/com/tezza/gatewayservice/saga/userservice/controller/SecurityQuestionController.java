package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.SecurityQuestionCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.SecurityQuestionDTO;
import com.tezza.gatewayservice.saga.userservice.service.SecurityQuestionService;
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
@RequestMapping("/api/security-questions")
public class SecurityQuestionController {
    private final SecurityQuestionService securityQuestionService;

    public SecurityQuestionController(SecurityQuestionService securityQuestionService) {
        this.securityQuestionService = securityQuestionService;
    }

    @PostMapping("")
    @ModulePermission(module = ApplicationModules.SECURITY_QUESTION, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody SecurityQuestionDTO dto) {
        GenericResponse response = securityQuestionService.save(dto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.SECURITY_QUESTION, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SecurityQuestionDTO dto) {
        GenericResponse response = securityQuestionService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("")
    @ModulePermission(module = ApplicationModules.SECURITY_QUESTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(SecurityQuestionCriteria criteria, @ParameterObject Pageable pageable) {
        GenericResponse response = securityQuestionService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.SECURITY_QUESTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(SecurityQuestionCriteria criteria) {
        GenericResponse response = securityQuestionService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/setup")
    @ModulePermission(module = ApplicationModules.SECURITY_QUESTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getSetupQuestions() {
        GenericResponse response = securityQuestionService.getSetupQuestions();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.SECURITY_QUESTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = securityQuestionService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.SECURITY_QUESTION, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = securityQuestionService.delete(id);
        return ResponseEntity.ok(response);
    }
}
