package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.LoanDisbursementCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanDisbursementDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanDisbursementService;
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
@RequestMapping("/api/loan-disbursements")
@Tag(name = "Loan Disbursements Controller", description = "Loan Disbursements operations")
public class LoanDisbursementController {
    private final LoanDisbursementService loanDisbursementService;

    public LoanDisbursementController(LoanDisbursementService loanDisbursementService) {
        this.loanDisbursementService = loanDisbursementService;
    }

    @Operation(summary = "Create a new loan disbursement")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan disbursement creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanDisbursementDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan disbursement created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanDisbursementDTO dto) {
        GenericResponse response = loanDisbursementService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan disbursement")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan disbursement update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanDisbursementDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan disbursement updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanDisbursementDTO dto) {
        GenericResponse response = loanDisbursementService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan disbursements by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan disbursements")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanDisbursementCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = loanDisbursementService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan disbursements by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan disbursements")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanDisbursementCriteria criteria) {
        GenericResponse response = loanDisbursementService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan disbursement by ID")
    @ApiResponse(responseCode = "200", description = "Loan disbursement found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = loanDisbursementService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan disbursement by ID")
    @ApiResponse(responseCode = "200", description = "Loan disbursement deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = loanDisbursementService.delete(id);
        return ResponseEntity.ok(response);
    }
}
