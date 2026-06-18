package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.LoanHistoryRequestCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.LoanHistoryRequestDTO;
import com.tezza.gatewayservice.saga.userservice.service.LoanHistoryRequestService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/loan-history-requests")
@Tag(name = "Loan History Requests Controller", description = "Loan History Requests operations")
public class LoanHistoryRequestController {

    private final LoanHistoryRequestService loanHistoryRequestService;

    public LoanHistoryRequestController(LoanHistoryRequestService loanHistoryRequestService) {
        this.loanHistoryRequestService = loanHistoryRequestService;
    }

    @Operation(summary = "Create a new loan history request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan history request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanHistoryRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan history request created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanHistoryRequestDTO dto) {
        GenericResponse response = loanHistoryRequestService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan history request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan history request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanHistoryRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan history request updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanHistoryRequestDTO dto) {
        GenericResponse response = loanHistoryRequestService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan history requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan history requests")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanHistoryRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = loanHistoryRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan history requests by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan history requests")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanHistoryRequestCriteria criteria) {
        GenericResponse response = loanHistoryRequestService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan history request by ID")
    @ApiResponse(responseCode = "200", description = "Loan history request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = loanHistoryRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan history request by ID")
    @ApiResponse(responseCode = "200", description = "Loan history request deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = loanHistoryRequestService.delete(id);
        return ResponseEntity.ok(response);
    }
}