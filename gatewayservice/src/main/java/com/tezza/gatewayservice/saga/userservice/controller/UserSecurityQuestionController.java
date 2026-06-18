package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.UserSecurityQuestionCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.UserSecurityQuestionDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserSecurityQuestionValidationDTO;
import com.tezza.gatewayservice.saga.userservice.service.UserSecurityQuestionService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-security-questions")
public class UserSecurityQuestionController {
    private final UserSecurityQuestionService userSecurityQuestionService;

    public UserSecurityQuestionController(UserSecurityQuestionService userSecurityQuestionService) {
        this.userSecurityQuestionService = userSecurityQuestionService;
    }

    @PostMapping("")
    @ModulePermission(module = ApplicationModules.USER_SECURITY_QUESTION, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody List<UserSecurityQuestionDTO> dto) {
        GenericResponse response = userSecurityQuestionService.save(dto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.USER_SECURITY_QUESTION, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody UserSecurityQuestionDTO dto) {
        GenericResponse response = userSecurityQuestionService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("")
    @ModulePermission(module = ApplicationModules.USER_SECURITY_QUESTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(UserSecurityQuestionCriteria criteria, @ParameterObject Pageable pageable) {
        GenericResponse response = userSecurityQuestionService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.USER_SECURITY_QUESTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(UserSecurityQuestionCriteria criteria) {
        GenericResponse response = userSecurityQuestionService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.USER_SECURITY_QUESTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = userSecurityQuestionService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/reset")
    public ResponseEntity<?> getForPasswordReset(@RequestParam String username) {
        GenericResponse response = userSecurityQuestionService.findForPasswordReset(username);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/configured-for-reset")
    public ResponseEntity<?> getConfiguredForPasswordReset(@RequestParam String username) {
        GenericResponse response = userSecurityQuestionService.findForPasswordReset(username);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/validate-for-reset")
    public ResponseEntity<?> validateForPasswordReset(@RequestParam String username,
                                                      @RequestBody List<UserSecurityQuestionValidationDTO> dto) {
        Object response = userSecurityQuestionService.validateForPasswordReset(username, dto);
        if (response instanceof ResponseEntity<?> responseEntity) {
            return responseEntity;
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.USER_SECURITY_QUESTION, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = userSecurityQuestionService.delete(id);
        return ResponseEntity.ok(response);
    }
}
