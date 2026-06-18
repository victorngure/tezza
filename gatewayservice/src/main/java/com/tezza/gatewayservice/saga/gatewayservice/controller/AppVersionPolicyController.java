package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.AppVersionPolicyCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dto.AppVersionPolicyDTO;
import com.tezza.gatewayservice.saga.gatewayservice.service.AppVersionPolicyService;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/app-version-policies")
@Tag(name = "App Version Policy Controller", description = "App version policy operations")
public class AppVersionPolicyController {
    private static final Logger log = LoggerFactory.getLogger(AppVersionPolicyController.class);

    private final AppVersionPolicyService appVersionPolicyService;

    public AppVersionPolicyController(AppVersionPolicyService appVersionPolicyService) {
        this.appVersionPolicyService = appVersionPolicyService;
    }

    @Operation(summary = "Create a new app version policy", operationId = "createAppVersionPolicy")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The app version policy creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = AppVersionPolicyDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The app version policy has been successfully created")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided app version policy data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.APP_VERSION_POLICY, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> create(@RequestBody AppVersionPolicyDTO appVersionPolicyDTO) {
        log.debug("REST request to save AppVersionPolicy : {}", appVersionPolicyDTO);
        GenericResponse response = appVersionPolicyService.save(appVersionPolicyDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing app version policy", operationId = "updateAppVersionPolicy")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The app version policy update request",
            required = true,
            content = @Content(schema = @Schema(implementation = AppVersionPolicyDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The app version policy has been successfully updated")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided app version policy data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the app version policy with the given ID does not exist")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.APP_VERSION_POLICY, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody AppVersionPolicyDTO appVersionPolicyDTO) {
        log.debug("REST request to update AppVersionPolicy : {}", id);
        GenericResponse response = appVersionPolicyService.update(id, appVersionPolicyDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get app version policies by criteria", operationId = "getAllAppVersionPolicies")
    @ApiResponse(responseCode = "200", description = "List of app version policies matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.APP_VERSION_POLICY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(AppVersionPolicyCriteria criteria, @ParameterObject Pageable pageable) {
        log.debug("REST request to get AppVersionPolicies by criteria: {}", criteria);
        GenericResponse response = appVersionPolicyService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count app version policies by criteria", operationId = "countAppVersionPolicies")
    @ApiResponse(responseCode = "200", description = "The number of app version policies matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.APP_VERSION_POLICY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(AppVersionPolicyCriteria criteria) {
        log.debug("REST request to count AppVersionPolicies by criteria: {}", criteria);
        GenericResponse response = appVersionPolicyService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get an app version policy by ID", operationId = "getAppVersionPolicyById")
    @ApiResponse(responseCode = "200", description = "The app version policy with the specified ID")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the app version policy with the given ID does not exist")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.APP_VERSION_POLICY, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        log.debug("REST request to get AppVersionPolicy : {}", id);
        GenericResponse response = appVersionPolicyService.findOne(id);
        return ResponseEntity.ok(response);
    }
}
