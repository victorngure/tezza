package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.tezza.gatewayservice.saga.gatewayservice.service.OperationKeyService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/maker-checker/operation-keys")
@Tag(name = "Maker Checker Operation Key Controller", description = "Maker checker operation key operations")
public class MakerCheckerOperationKeyController {

    private final OperationKeyService operationKeyService;

    public MakerCheckerOperationKeyController(OperationKeyService operationKeyService) {
        this.operationKeyService = operationKeyService;
    }

    @Operation(summary = "Get all maker checker operation keys", operationId = "getMakerCheckerOperationKeys")
    @ApiResponse(responseCode = "200", description = "List of maker checker operation keys")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_CONFIG, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getOperationKeys() {
        List<String> operationKeys = operationKeyService.getOperationKeys();
        return ResponseEntity.ok(GenericResponse.success("Maker checker operation keys retrieved successfully.", operationKeys));
    }
}
