package com.tezza.gatewayservice.saga.productservice.controller;

import com.tezza.gatewayservice.saga.productservice.criteria.ChargeCriteria;
import com.tezza.gatewayservice.saga.productservice.dto.ChargeDTO;
import com.tezza.gatewayservice.saga.productservice.service.ChargeService;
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
@RequestMapping("/api/charges")
public class ChargeController {
    private static final Logger log = LoggerFactory.getLogger(ChargeController.class);

    private final ChargeService chargeService;

    public ChargeController(ChargeService chargeService) {
        this.chargeService = chargeService;
    }

    @Operation(summary = "Create a new charge")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The charge creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = ChargeDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Charge created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.CHARGE, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> create(@RequestBody ChargeDTO dto) {
        GenericResponse response = chargeService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing charge")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The charge update request",
            required = true,
            content = @Content(schema = @Schema(implementation = ChargeDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Charge updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.CHARGE, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ChargeDTO dto) {
        GenericResponse response = chargeService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get charges by criteria")
    @ApiResponse(responseCode = "200", description = "List of charges")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.CHARGE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(
            ChargeCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = chargeService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count charges by criteria")
    @ApiResponse(responseCode = "200", description = "Number of charges")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.CHARGE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(ChargeCriteria criteria) {
        GenericResponse response = chargeService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a charge by ID")
    @ApiResponse(responseCode = "200", description = "Charge found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.CHARGE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = chargeService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a charge by ID")
    @ApiResponse(responseCode = "200", description = "Charge deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.CHARGE, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = chargeService.delete(id);
        return ResponseEntity.ok(response);
    }
}