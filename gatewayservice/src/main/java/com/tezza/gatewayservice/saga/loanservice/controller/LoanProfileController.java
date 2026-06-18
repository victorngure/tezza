package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.dto.LoanProfileDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanProfileService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/loan-profile")
@Tag(name = "Loan Profile Controller", description = "Loan Profile operations")
public class LoanProfileController {
    private final LoanProfileService loanProfileService;

    public  LoanProfileController(LoanProfileService loanProfileService) {
        this.loanProfileService = loanProfileService;
    }

    @Operation(summary = "Get the loan profile for the authenticated user")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Loan profile request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanProfileDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Get customer loan profile")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_PROFILE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getLoanProfile() {
        GenericResponse response = loanProfileService.getLoanProfile();
        return ResponseEntity.ok(response);
    }
}
