package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.LoanApplicationCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanApplicationDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanApplicationService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.RetrieveToken;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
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
@RequestMapping("/api/loan-applications")
@Tag(name = "Loan Applications Controller", description = "Loan Applications operations")
public class LoanApplicationController {
    private static final Logger log = LoggerFactory.getLogger(LoanApplicationController.class);

    private final LoanApplicationService loanApplicationService;

    public LoanApplicationController(LoanApplicationService loanApplicationService) {
        this.loanApplicationService = loanApplicationService;
    }

    @Operation(summary = "Create a new loan application")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan application creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanApplicationDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan application created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_APPLICATION, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanApplicationDTO dto, HttpServletRequest request) {
        log.debug("REST request to create LoanApplication: {}", dto);
        String token = RetrieveToken.getToken(request);

        Object response = loanApplicationService.save(dto, token);
        if (response instanceof ResponseEntity<?> responseEntity) {
            return responseEntity;
        }
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan application")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan application update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanApplicationDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan application updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_APPLICATION, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanApplicationDTO dto) {
        log.debug("REST request to update LoanApplication id={}", id);
        GenericResponse response = loanApplicationService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan applications by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan applications")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_APPLICATION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanApplicationCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get LoanApplications by criteria: {}", criteria);
        GenericResponse response = loanApplicationService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan applications by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan applications")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_APPLICATION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanApplicationCriteria criteria) {
        log.debug("REST request to count LoanApplications by criteria: {}", criteria);
        GenericResponse response = loanApplicationService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan application by ID")
    @ApiResponse(responseCode = "200", description = "Loan application found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_APPLICATION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        log.debug("REST request to get LoanApplication : {}", id);
        GenericResponse response = loanApplicationService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan application by ID")
    @ApiResponse(responseCode = "200", description = "Loan application deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_APPLICATION, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        log.debug("REST request to delete LoanApplication : {}", id);
        GenericResponse response = loanApplicationService.delete(id);
        return ResponseEntity.ok(response);
    }
}
