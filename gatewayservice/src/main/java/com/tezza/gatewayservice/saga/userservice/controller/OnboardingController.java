package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.OnboardingCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.OnboardingDTO;
import com.tezza.gatewayservice.saga.userservice.service.OnboardingService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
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
@RequestMapping("api/onboarding")
@Tag(name = "Onboarding Controller", description = "Onboarding operations")
@Tag(name = "Onboarding Controller", description = "Onboarding operations")
public class OnboardingController {
    private static final Logger log = LoggerFactory.getLogger(OnboardingController.class);

    private final OnboardingService onboardingService;

    public OnboardingController(OnboardingService onboardingService) {
        this.onboardingService = onboardingService;
    }

    @Operation(summary = "Onboard a new user", operationId = "onboardUser")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The onboarding request containing user details",
            required = true,
            content = @Content(schema = @Schema(implementation = OnboardingDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The user has been successfully onboarded")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("")
    public ResponseEntity<?> save(@Valid @RequestBody OnboardingDTO onboardingDTO)  {
        log.info("REST onboarding request for User : {}", onboardingDTO.getNationalId());
        GenericResponse response = onboardingService.save(onboardingDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get onboarding requests", operationId = "listOnboardingRequests")
    @ApiResponse(responseCode = "200", description = "List of onboarding requests matching the criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.ONBOARDING, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> list(
            OnboardingCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Onboaroarding Requests by criteria: {}", criteria);
        GenericResponse response = onboardingService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Validate an onboarding request", operationId = "validateOnboardingRequest")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The onboarding request details to validate",
            required = true,
            content = @Content(schema = @Schema(implementation = OnboardingDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Onboarding request validated successfully")
    @ApiResponse(responseCode = "400", description = "Bad Request if validation fails or data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("/validate")
    public ResponseEntity<?> validate(@Valid @RequestBody OnboardingDTO onboardingDTO) {
        log.info("REST validate onboarding request for User : {}", onboardingDTO.getNationalId());

        GenericResponse response = onboardingService.validate(onboardingDTO);
        return ResponseEntity.ok(response);
    }

}
