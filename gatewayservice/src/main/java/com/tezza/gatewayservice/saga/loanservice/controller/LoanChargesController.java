package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.LoanChargesCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanChargesDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanChargesService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/loan-charges")
@Tag(name = "Loan Charges Controller", description = "Loan Charges operations")
public class LoanChargesController {
    private static final Logger log = LoggerFactory.getLogger(LoanChargesController.class);

    private final LoanChargesService loanChargesService;

    public LoanChargesController(LoanChargesService loanChargesService) {
        this.loanChargesService = loanChargesService;
    }

    @Operation(summary = "Create a new loan charge")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan charge creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanChargesDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan charge created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_CHARGES, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanChargesDTO dto) {
        GenericResponse response = loanChargesService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan charge")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan charge update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanChargesDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan charge updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_CHARGES, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanChargesDTO dto) {
        GenericResponse response = loanChargesService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan charges by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan charges")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_CHARGES, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanChargesCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = loanChargesService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan charges by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan charges")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_CHARGES, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanChargesCriteria criteria) {
        GenericResponse response = loanChargesService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan charge by ID")
    @ApiResponse(responseCode = "200", description = "Loan charge found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_CHARGES, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = loanChargesService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan charge by ID")
    @ApiResponse(responseCode = "200", description = "Loan charge deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_CHARGES, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = loanChargesService.delete(id);
        return ResponseEntity.ok(response);
    }
}
