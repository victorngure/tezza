package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.LoanRepaymentCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanRepaymentDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanRepaymentService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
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

@RestController
@RequestMapping("/api/loan-repayments")
@Tag(name = "Loan Repayment Controller", description = "Loan Repayment operations")
public class LoanRepaymentController {
    private final LoanRepaymentService loanRepaymentService;

    public LoanRepaymentController(LoanRepaymentService loanRepaymentService) {
        this.loanRepaymentService = loanRepaymentService;
    }

    @Operation(
        summary = "Create a new loan repayment",
        description = "Creates a new loan repayment record.",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan repayment creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanRepaymentDTO.class))
        ),
        responses = {
            @ApiResponse(responseCode = "200", description = "Loan repayment created", content = @Content(schema = @Schema(implementation = GenericResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
        }
    )
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_REPAYMENT, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> save(@RequestBody LoanRepaymentDTO dto) {
        GenericResponse response = loanRepaymentService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan repayment")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_REPAYMENT, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanRepaymentDTO dto) {
        GenericResponse response = loanRepaymentService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan repayments by criteria")
    @GetMapping("")
    public ResponseEntity<?> getAll(
            LoanRepaymentCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = loanRepaymentService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan repayments by criteria")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_REPAYMENT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanRepaymentCriteria criteria) {
        GenericResponse response = loanRepaymentService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan repayment by ID")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_REPAYMENT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = loanRepaymentService.findOne(id);
        return ResponseEntity.ok(response);
    }

//    @Operation(summary = "Delete a loan repayment by ID")
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> delete(@PathVariable Long id) {
//        GenericResponse response = loanRepaymentService.delete(id);
//        return ResponseEntity.ok(response);
//    }
}

