package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.dto.LoanProfileDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanProcessingHistoryService;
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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loan-processing-history")
@Tag(name = "Loan Processing History Controller", description = "Loan Processing History operations")
public class LoanProcessingHistoryController {
    private final LoanProcessingHistoryService loanProcessingHistoryService;

    public  LoanProcessingHistoryController(LoanProcessingHistoryService loanProcessingHistoryService) {
        this.loanProcessingHistoryService = loanProcessingHistoryService;
    }

    @Operation(summary = "Get the loan processing history loan reference")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "loan processing history",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanProfileDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Get loan processing history")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_PROCESSING_HISTORY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> get(@RequestParam String loanReference) {
        GenericResponse response = loanProcessingHistoryService.get(loanReference);
        return ResponseEntity.ok(response);
    }
}
