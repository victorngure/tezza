package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.service.UserProcessingHistoryService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user-processing-history")
@Tag(name = "User Processing History Controller", description = "User Processing History operations")
public class UserProcessingHistoryController {
    private final UserProcessingHistoryService userProcessingHistoryService;

    public UserProcessingHistoryController(UserProcessingHistoryService userProcessingHistoryService) {
        this.userProcessingHistoryService = userProcessingHistoryService;
    }

    @Operation(summary = "Get user processing history by national ID")
    @ApiResponse(responseCode = "200", description = "Get user processing history")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.USER_PROCESSING_HISTORY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> get(@RequestParam String nationalId) {
        GenericResponse response = userProcessingHistoryService.get(nationalId);
        return ResponseEntity.ok(response);
    }
}
