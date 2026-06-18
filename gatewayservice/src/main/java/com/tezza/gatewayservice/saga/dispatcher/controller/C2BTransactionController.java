package com.tezza.gatewayservice.saga.dispatcher.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tezza.gatewayservice.saga.dispatcher.criteria.C2BTransactionCriteria;
import com.tezza.gatewayservice.saga.dispatcher.dto.C2BPaybillResultDTO;
import com.tezza.gatewayservice.saga.dispatcher.dto.C2BTransactionDTO;
import com.tezza.gatewayservice.saga.dispatcher.dto.C2BTransactionResultDTO;
import com.tezza.gatewayservice.saga.dispatcher.service.C2BTransactionService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/c2b-transactions")
public class C2BTransactionController {
    private final Logger log = LoggerFactory.getLogger(C2BTransactionController.class);

    private final C2BTransactionService c2BTransactionService;

    public C2BTransactionController(C2BTransactionService c2BTransactionService) {
        this.c2BTransactionService = c2BTransactionService;
    }

    @Operation(summary = "Create a new C2B transaction")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The C2B transaction request body",
            required = true,
            content = @Content(schema = @Schema(implementation = C2BTransactionDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "C2B transaction created",
            content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @PostMapping
    @ModulePermission(module = ApplicationModules.C2B_TRANSACTION, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> save(@RequestBody C2BTransactionDTO c2BTransactionDTO) throws JsonProcessingException {
        log.info("REST request to save C2BTransaction : {}", c2BTransactionDTO);

        GenericResponse response = c2BTransactionService.save(c2BTransactionDTO);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "C2B transaction result callback processing")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The C2B transaction result callback request",
            required = true,
            content = @Content(schema = @Schema(implementation = C2BTransactionResultDTO.class))
    )
    @PostMapping("/results")
    public ResponseEntity<?> processResultCallback(@RequestBody C2BPaybillResultDTO callbackDTO) {

        log.info("Received C2B Transaction Result Callback: {}", callbackDTO);

        GenericResponse response = c2BTransactionService.processResultCallback(callbackDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Find C2B transactions by criteria")
    @ApiResponse(responseCode = "200", description = "List of C2B transactions",
            content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.C2B_TRANSACTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> findByCriteria(
            C2BTransactionCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.info("REST request to find C2BTransactions by criteria: {}", criteria);
        GenericResponse response = c2BTransactionService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Find C2B processing history")
    @ApiResponse(responseCode = "200", description = "Transaction processing history", content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @GetMapping("/history")
    @ModulePermission(module = ApplicationModules.TRANSACTION_PROCESSING_HISTORY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getTransactionHistory(@RequestParam String transactionReference) {
        log.info("REST request to get transaction processing history: {}", transactionReference);
        GenericResponse response = c2BTransactionService.getTransactionHistory(transactionReference);
        return ResponseEntity.ok(response);
    }
}
