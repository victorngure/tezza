package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerConfigCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerConfigDTO;
import com.tezza.gatewayservice.saga.gatewayservice.service.MakerCheckerConfigService;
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
@RequestMapping("/api/maker-checker-configs")
@Tag(name = "Maker Checker Config Controller", description = "Maker checker config operations")
public class MakerCheckerConfigController {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerConfigController.class);

    private final MakerCheckerConfigService makerCheckerConfigService;

    public MakerCheckerConfigController(MakerCheckerConfigService makerCheckerConfigService) {
        this.makerCheckerConfigService = makerCheckerConfigService;
    }

    @Operation(summary = "Create a new maker checker config", operationId = "createMakerCheckerConfig")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The maker checker config creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = MakerCheckerConfigDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The maker checker config has been successfully created")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided maker checker config data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_CONFIG, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> create(@RequestBody MakerCheckerConfigDTO makerCheckerConfigDTO) {
        log.debug("REST request to save MakerCheckerConfig : {}", makerCheckerConfigDTO);
        GenericResponse response = makerCheckerConfigService.save(makerCheckerConfigDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing maker checker config", operationId = "updateMakerCheckerConfig")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The maker checker config update request",
            required = true,
            content = @Content(schema = @Schema(implementation = MakerCheckerConfigDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The maker checker config has been successfully updated")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided maker checker config data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the maker checker config with the given ID does not exist")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_CONFIG, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody MakerCheckerConfigDTO makerCheckerConfigDTO) {
        log.debug("REST request to update MakerCheckerConfig : {}", id);
        GenericResponse response = makerCheckerConfigService.update(id, makerCheckerConfigDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get maker checker configs by criteria", operationId = "getAllMakerCheckerConfigs")
    @ApiResponse(responseCode = "200", description = "List of maker checker configs matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_CONFIG, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(MakerCheckerConfigCriteria criteria, @ParameterObject Pageable pageable) {
        log.debug("REST request to get MakerCheckerConfigs by criteria: {}", criteria);
        GenericResponse response = makerCheckerConfigService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count maker checker configs by criteria", operationId = "countMakerCheckerConfigs")
    @ApiResponse(responseCode = "200", description = "The number of maker checker configs matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_CONFIG, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(MakerCheckerConfigCriteria criteria) {
        log.debug("REST request to count MakerCheckerConfigs by criteria: {}", criteria);
        GenericResponse response = makerCheckerConfigService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a maker checker config by ID", operationId = "getMakerCheckerConfigById")
    @ApiResponse(responseCode = "200", description = "The maker checker config with the specified ID")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the maker checker config with the given ID does not exist")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_CONFIG, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        log.debug("REST request to get MakerCheckerConfig : {}", id);
        GenericResponse response = makerCheckerConfigService.findOne(id);
        return ResponseEntity.ok(response);
    }
}
