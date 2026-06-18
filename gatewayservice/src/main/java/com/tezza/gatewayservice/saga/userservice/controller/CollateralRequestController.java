package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.CollateralRequestCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.CollateralRequestDTO;
import com.tezza.gatewayservice.saga.userservice.service.CollateralRequestService;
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
@RequestMapping("/api/collateral-requests")
@Tag(name = "Collateral Request Controller", description = "Collateral Request operations")
public class CollateralRequestController {

    private final CollateralRequestService collateralRequestService;

    public CollateralRequestController(CollateralRequestService collateralRequestService) {
        this.collateralRequestService = collateralRequestService;
    }

    @Operation(summary = "Create a new collateral request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The collateral request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = CollateralRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Collateral request created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.COLLATERAL_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody CollateralRequestDTO dto) {
        GenericResponse response = collateralRequestService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing collateral request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The collateral request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = CollateralRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Collateral request updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.COLLATERAL_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CollateralRequestDTO dto) {
        GenericResponse response = collateralRequestService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get collateral requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of collateral requests")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.COLLATERAL_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            CollateralRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = collateralRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count collateral requests by criteria")
    @ApiResponse(responseCode = "200", description = "Number of collateral requests")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.COLLATERAL_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(CollateralRequestCriteria criteria) {
        GenericResponse response = collateralRequestService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a collateral request by ID")
    @ApiResponse(responseCode = "200", description = "Collateral request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.COLLATERAL_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = collateralRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a collateral request by ID")
    @ApiResponse(responseCode = "200", description = "Collateral request deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.COLLATERAL_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = collateralRequestService.delete(id);
        return ResponseEntity.ok(response);
    }
}