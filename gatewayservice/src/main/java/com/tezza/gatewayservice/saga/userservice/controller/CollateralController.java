package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.CollateralCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.CollateralDTO;
import com.tezza.gatewayservice.saga.userservice.service.CollateralService;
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
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/collaterals")
@Tag(name = "Collateral Controller", description = "Collateral operations")
public class CollateralController {

    private final CollateralService collateralService;

    public CollateralController(CollateralService collateralService) {
        this.collateralService = collateralService;
    }

    @Operation(summary = "Create a new collateral")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The collateral creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = CollateralDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Collateral created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.COLLATERAL, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody CollateralDTO dto) {
        GenericResponse response = collateralService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing collateral")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The collateral update request",
            required = true,
            content = @Content(schema = @Schema(implementation = CollateralDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Collateral updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.COLLATERAL, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CollateralDTO dto) {
        GenericResponse response = collateralService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get collaterals by criteria")
    @ApiResponse(responseCode = "200", description = "List of collaterals")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.COLLATERAL, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            CollateralCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = collateralService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count collaterals by criteria")
    @ApiResponse(responseCode = "200", description = "Number of collaterals")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.COLLATERAL, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(CollateralCriteria criteria) {
        GenericResponse response = collateralService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a collateral by ID")
    @ApiResponse(responseCode = "200", description = "Collateral found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.COLLATERAL, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = collateralService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a collateral by ID")
    @ApiResponse(responseCode = "200", description = "Collateral deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.COLLATERAL, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = collateralService.delete(id);
        return ResponseEntity.ok(response);
    }
}