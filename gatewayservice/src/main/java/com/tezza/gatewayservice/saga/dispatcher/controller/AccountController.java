package com.tezza.gatewayservice.saga.dispatcher.controller;

import com.tezza.gatewayservice.saga.dispatcher.criteria.AccountCriteria;
import com.tezza.gatewayservice.saga.dispatcher.dto.AccountDTO;
import com.tezza.gatewayservice.saga.dispatcher.service.AccountService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final Logger log = LoggerFactory.getLogger(AccountController.class);

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @Operation(summary = "Create a new account")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The account request body",
            required = true,
            content = @Content(schema = @Schema(implementation = AccountDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Account created",
            content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @PostMapping
    @ModulePermission(module = ApplicationModules.ACCOUNT, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> createAccount(@RequestBody AccountDTO dto) {
        log.info("REST request to create Account : {}", dto);
        GenericResponse response = accountService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update account")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCOUNT, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> updateAccount(@PathVariable Long id, @RequestBody AccountDTO dto) {
        log.info("REST request to update Account id {}: {}", id, dto);
        GenericResponse response = accountService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get account by id")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCOUNT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAccount(@PathVariable Long id) {
        log.info("REST request to get Account : {}", id);
        GenericResponse response = accountService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Find accounts by criteria")
    @GetMapping
    @ModulePermission(module = ApplicationModules.ACCOUNT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAllAccounts(AccountCriteria criteria, @ParameterObject Pageable pageable) {
        log.info("REST request to find Accounts by criteria: {}", criteria);
        GenericResponse response = accountService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete account")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCOUNT, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> deleteAccount(@PathVariable Long id) {
        log.info("REST request to delete Account : {}", id);
        GenericResponse response = accountService.delete(id);
        return ResponseEntity.ok(response);
    }
}
