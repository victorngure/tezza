package com.tezza.gatewayservice.saga.dispatcher.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tezza.gatewayservice.saga.dispatcher.criteria.B2CTransactionCriteria;
import com.tezza.gatewayservice.saga.dispatcher.dto.B2CTransactionDTO;
import com.tezza.gatewayservice.saga.dispatcher.dto.B2CTransactionResultDTO;
import com.tezza.gatewayservice.saga.dispatcher.service.B2CTransactionService;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/b2c-transactions")
@Tag(name = "B2C Transaction Controller", description = "B2C Transaction operations")
public class B2CTransactionController {
    private final Logger log = LoggerFactory.getLogger(B2CTransactionController.class);

    private final B2CTransactionService b2CTransactionService;

    public B2CTransactionController(B2CTransactionService b2CTransactionService) {
        this.b2CTransactionService = b2CTransactionService;
    }

    @Operation(summary = "Create a new B2C transaction")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The B2C transaction request body",
            required = true,
            content = @Content(schema = @Schema(implementation = B2CTransactionDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "B2C transaction created",
            content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @PostMapping
    @ModulePermission(module = ApplicationModules.B2C_TRANSACTION, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> save(@RequestBody B2CTransactionDTO b2cTransactionDTO)  throws JsonProcessingException {
        log.info("REST request to save B2CTransaction : {}", b2cTransactionDTO);

        GenericResponse response = b2CTransactionService.save(b2cTransactionDTO);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "B2C transaction result callback processing")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The B2C transaction result callback request",
            required = true,
            content = @Content(schema = @Schema(implementation = B2CTransactionResultDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "B2C transaction result callback created")
    @PostMapping("/results")
    public ResponseEntity<?> processResultCallback(@RequestBody B2CTransactionResultDTO callbackDTO)     {
        log.info("Received B2C Transaction Result Callback: {}", callbackDTO);
        GenericResponse response = b2CTransactionService.processResultCallback(callbackDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Find B2C transactions by criteria")
    @ApiResponse(responseCode = "200", description = "List of B2C transactions",
            content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.B2C_TRANSACTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> findByCriteria(
            B2CTransactionCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.info("REST request to find B2CTransactions by criteria: {}", criteria);
        GenericResponse response = b2CTransactionService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Find B2C processing history")
    @ApiResponse(responseCode = "200", description = "Transaction processing history", content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @GetMapping("/history")
    @ModulePermission(module = ApplicationModules.TRANSACTION_PROCESSING_HISTORY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getTransactionHistory(@RequestParam String transactionReference) {
        log.info("REST request to get transaction processing history: {}", transactionReference);
        GenericResponse response = b2CTransactionService.getTransactionHistory(transactionReference);
        return ResponseEntity.ok(response);
    }
}
