package com.tezza.gatewayservice.saga.productservice.controller;

import com.tezza.gatewayservice.saga.productservice.criteria.ChargeRequestCriteria;
import com.tezza.gatewayservice.saga.productservice.dto.ChargeRequestDTO;
import com.tezza.gatewayservice.saga.productservice.service.ChargeRequestService;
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
@RequestMapping("/api/charge-requests")
public class ChargeRequestController {
    private static final Logger log = LoggerFactory.getLogger(ChargeRequestController.class);

    private final ChargeRequestService chargeRequestService;

    public ChargeRequestController(ChargeRequestService chargeRequestService) {
        this.chargeRequestService = chargeRequestService;
    }

    @Operation(summary = "Create a new charge request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The charge request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = ChargeRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Charge request created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.CHARGE_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> create(@RequestBody ChargeRequestDTO dto) {
        GenericResponse response = chargeRequestService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing charge request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The charge request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = ChargeRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Charge request updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.CHARGE_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ChargeRequestDTO dto) {
        GenericResponse response = chargeRequestService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get charge requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of charge requests")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.CHARGE_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(
            ChargeRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = chargeRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count charge requests by criteria")
    @ApiResponse(responseCode = "200", description = "Number of charge requests")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.CHARGE_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(ChargeRequestCriteria criteria) {
        GenericResponse response = chargeRequestService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a charge request by ID")
    @ApiResponse(responseCode = "200", description = "Charge request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.CHARGE_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = chargeRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a charge request by ID")
    @ApiResponse(responseCode = "200", description = "Charge request deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.CHARGE_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = chargeRequestService.delete(id);
        return ResponseEntity.ok(response);
    }
}