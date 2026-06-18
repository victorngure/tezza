package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.LoanHistoryCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.LoanHistoryDTO;
import com.tezza.gatewayservice.saga.userservice.service.LoanHistoryService;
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
@RequestMapping("/api/loan-history")
@Tag(name = "Loan History Controller", description = "Loan History operations")
public class LoanHistoryController {

    private final LoanHistoryService loanHistoryService;

    public LoanHistoryController(LoanHistoryService loanHistoryService) {
        this.loanHistoryService = loanHistoryService;
    }

    @Operation(summary = "Create a new loan history")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan history creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanHistoryDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan history created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanHistoryDTO dto) {
        GenericResponse response = loanHistoryService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan history")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan history update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanHistoryDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan history updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanHistoryDTO dto) {
        GenericResponse response = loanHistoryService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan histories by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan histories")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanHistoryCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = loanHistoryService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan histories by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan histories")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanHistoryCriteria criteria) {
        GenericResponse response = loanHistoryService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan history by ID")
    @ApiResponse(responseCode = "200", description = "Loan history found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = loanHistoryService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan history by ID")
    @ApiResponse(responseCode = "200", description = "Loan history deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_HISTORY, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = loanHistoryService.delete(id);
        return ResponseEntity.ok(response);
    }
}