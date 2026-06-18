package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.LoanContractCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanContractDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanContractService;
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
@RequestMapping("/api/loan-contracts")
@Tag(name = "Loan Contracts Controller", description = "Loan Contracts operations")
public class LoanContractController {
    private static final Logger log = LoggerFactory.getLogger(LoanContractController.class);

    private final LoanContractService loanContractService;

    public LoanContractController(LoanContractService loanContractService) {
        this.loanContractService = loanContractService;
    }

    @Operation(summary = "Create a new loan contract")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan contract creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanContractDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan contract created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_CONTRACT, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanContractDTO dto) {
        GenericResponse response = loanContractService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan contract")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan contract update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanContractDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan contract updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_CONTRACT, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanContractDTO dto) {
        GenericResponse response = loanContractService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan contracts by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan contracts")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_CONTRACT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanContractCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = loanContractService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan contracts by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan contracts")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_CONTRACT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanContractCriteria criteria) {
        GenericResponse response = loanContractService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan contract by ID")
    @ApiResponse(responseCode = "200", description = "Loan contract found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_CONTRACT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = loanContractService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan contract by ID")
    @ApiResponse(responseCode = "200", description = "Loan contract deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_CONTRACT, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = loanContractService.delete(id);
        return ResponseEntity.ok(response);
    }
}
