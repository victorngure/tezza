package com.tezza.gatewayservice.saga.dispatcher.controller;

import com.tezza.gatewayservice.saga.dispatcher.criteria.AccountBalanceRequestCriteria;
import com.tezza.gatewayservice.saga.dispatcher.dto.AccountBalanceRequestDTO;
import com.tezza.gatewayservice.saga.dispatcher.service.AccountBalanceRequestService;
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
@RequestMapping("/api/account-balance-requests")
public class AccountBalanceRequestController {
    private final Logger log = LoggerFactory.getLogger(AccountBalanceRequestController.class);

    private final AccountBalanceRequestService accountBalanceRequestService;

    public AccountBalanceRequestController(AccountBalanceRequestService accountBalanceRequestService) {
        this.accountBalanceRequestService = accountBalanceRequestService;
    }

    @Operation(summary = "Create account balance request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The account balance request body",
            required = true,
            content = @Content(schema = @Schema(implementation = AccountBalanceRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Account balance request created",
            content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @PostMapping
    @ModulePermission(module = ApplicationModules.ACCOUNT_BALANCE_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> createAccountBalanceRequest(@RequestBody AccountBalanceRequestDTO dto) {
        log.info("REST request to create AccountBalanceRequest : {}", dto);
        GenericResponse response = accountBalanceRequestService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update account balance request")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCOUNT_BALANCE_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> updateAccountBalanceRequest(@PathVariable Long id, @RequestBody AccountBalanceRequestDTO dto) {
        log.info("REST request to update AccountBalanceRequest id {}: {}", id, dto);
        GenericResponse response = accountBalanceRequestService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get account balance request by id")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCOUNT_BALANCE_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAccountBalanceRequest(@PathVariable Long id) {
        log.info("REST request to get AccountBalanceRequest : {}", id);
        GenericResponse response = accountBalanceRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Find account balance requests by criteria")
    @GetMapping
    @ModulePermission(module = ApplicationModules.ACCOUNT_BALANCE_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAllAccountBalanceRequests(
            AccountBalanceRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.info("REST request to find AccountBalanceRequests by criteria: {}", criteria);
        GenericResponse response = accountBalanceRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete account balance request")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCOUNT_BALANCE_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> deleteAccountBalanceRequest(@PathVariable Long id) {
        log.info("REST request to delete AccountBalanceRequest : {}", id);
        GenericResponse response = accountBalanceRequestService.delete(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Account balance callback processing")
    @PostMapping("/results")
    public ResponseEntity<?> processResultCallback(@RequestBody String callbackBody) {
        log.info("REST request to process AccountBalance callback.");
        GenericResponse response = accountBalanceRequestService.processResultCallback(callbackBody);
        return ResponseEntity.ok(response);
    }
}
