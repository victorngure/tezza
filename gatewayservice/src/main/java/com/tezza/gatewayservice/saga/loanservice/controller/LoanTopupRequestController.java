package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.LoanTopupRequestCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanTopupRequestDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanTopupRequestService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.RetrieveToken;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/loan-topup-requests")
@Tag(name = "Loan Topup Request Controller", description = "Loan Topup Request operations")
public class LoanTopupRequestController {
    private final LoanTopupRequestService loanTopupRequestService;

    public LoanTopupRequestController(LoanTopupRequestService loanTopupRequestService) {
        this.loanTopupRequestService = loanTopupRequestService;
    }

    @Operation(summary = "Create a new loan topup request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan topup request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanTopupRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan topup request created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_TOPUP_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanTopupRequestDTO dto, HttpServletRequest request) {
        String token = RetrieveToken.getToken(request);
        GenericResponse response = loanTopupRequestService.save(dto, token);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan topup request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan topup request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanTopupRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan topup request updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_TOPUP_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanTopupRequestDTO dto) {
        GenericResponse response = loanTopupRequestService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan topup requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan topup requests")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_TOPUP_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanTopupRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = loanTopupRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan topup requests by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan topup requests")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_TOPUP_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanTopupRequestCriteria criteria) {
        GenericResponse response = loanTopupRequestService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan topup request by ID")
    @ApiResponse(responseCode = "200", description = "Loan topup request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_TOPUP_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = loanTopupRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan topup request by ID")
    @ApiResponse(responseCode = "200", description = "Loan topup request deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_TOPUP_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = loanTopupRequestService.delete(id);
        return ResponseEntity.ok(response);
    }
}
