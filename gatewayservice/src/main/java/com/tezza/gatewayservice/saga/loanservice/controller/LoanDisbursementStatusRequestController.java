package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.LoanDisbursementStatusRequestCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanDisbursementStatusRequestDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanDisbursementStatusRequestService;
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
@RequestMapping("/api/loan-disbursement-status-requests")
@Tag(name = "Loan Disbursement Status Requests Controller", description = "Loan Disbursement Status Requests operations")
public class LoanDisbursementStatusRequestController {
    private final LoanDisbursementStatusRequestService service;

    public LoanDisbursementStatusRequestController(LoanDisbursementStatusRequestService service) {
        this.service = service;
    }

    @Operation(summary = "Create a new loan disbursement status request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan disbursement status request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanDisbursementStatusRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan disbursement status request created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT_STATUS_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanDisbursementStatusRequestDTO dto) {
        GenericResponse response = service.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan disbursement status request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan disbursement status request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanDisbursementStatusRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan disbursement status request updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT_STATUS_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanDisbursementStatusRequestDTO dto) {
        GenericResponse response = service.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan disbursement status requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan disbursement status requests")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT_STATUS_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanDisbursementStatusRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = service.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan disbursement status requests by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan disbursement status requests")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT_STATUS_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanDisbursementStatusRequestCriteria criteria) {
        GenericResponse response = service.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan disbursement status request by ID")
    @ApiResponse(responseCode = "200", description = "Loan disbursement status request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT_STATUS_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = service.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan disbursement status request by ID")
    @ApiResponse(responseCode = "200", description = "Loan disbursement status request deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_DISBURSEMENT_STATUS_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = service.delete(id);
        return ResponseEntity.ok(response);
    }
}
