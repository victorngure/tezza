package com.tezza.gatewayservice.saga.creditservice.controller;

import com.tezza.gatewayservice.saga.creditservice.service.CreditScoreService;
import com.tezza.gatewayservice.saga.userservice.dto.UserProfileDTO;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/credit-score")
@Tag(name = "Credit Score Controller", description = "Credit Score operations")
public class CreditScoreController {
    private static final Logger log = LoggerFactory.getLogger(CreditScoreController.class);

    private final UserService userService;
    private final CreditScoreService creditScoreService;

    public CreditScoreController(CreditScoreService creditScoreService, UserService userService) {
        this.userService = userService;
        this.creditScoreService = creditScoreService;
    }

    @Operation(summary = "Calculate user limit", operationId = "calculateUserLimit")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "The calculate limit request", required = true, content = @Content(schema = @Schema(implementation = UserProfileDTO.class)))
    @ApiResponse(responseCode = "200", description = "The calculated user limit")
    @ApiResponse(responseCode = "400", description = "Bad Request if the request is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @GetMapping("/{nationalId}/calculate-limit")
    @ModulePermission(module = ApplicationModules.SCORE_CARD, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> calculateLimit(@PathVariable String nationalId, HttpServletRequest request) {
        log.info("Calculating user limit for: {}", nationalId);

        String token = RetrieveToken.getToken(request);

        GenericResponse response = creditScoreService.calculateLimit(nationalId, token);
        return ResponseEntity.ok(response);
    }
}
