package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.AccessRuleCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.AccessRuleDTO;
import com.tezza.gatewayservice.saga.userservice.service.AccessRuleService;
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
@RequestMapping("/api/access-rules")
@Tag(name = "AccessRule Controller", description = "Access rule operations")
public class AccessRuleController {
    private static final Logger log = LoggerFactory.getLogger(AccessRuleController.class);

    private final AccessRuleService accessRuleService;

    public AccessRuleController(AccessRuleService accessRuleService) {
        this.accessRuleService = accessRuleService;
    }

    @Operation(summary = "Create a new access rule", operationId = "createAccessRule")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The access rule creation request containing access rule details",
            required = true,
            content = @Content(schema = @Schema(implementation = AccessRuleDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The access rule has been successfully created")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided access rule data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.ACCESS_RULE, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> createAccessRule(@RequestBody AccessRuleDTO accessRuleDTO) {
        log.debug("REST request to save AccessRule : {}", accessRuleDTO);
        GenericResponse response = accessRuleService.save(accessRuleDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing access rule", operationId = "updateAccessRule")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The access rule update request containing updated access rule details",
            required = true,
            content = @Content(schema = @Schema(implementation = AccessRuleDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The access rule has been successfully updated")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided access rule data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the access rule with the given ID does not exist")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCESS_RULE, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> updateAccessRule(
            @PathVariable Long id,
            @RequestBody AccessRuleDTO accessRuleDTO
    ) {
        log.debug("REST request to update AccessRule : {}", id);
        GenericResponse response = accessRuleService.update(id, accessRuleDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get access rules by criteria", operationId = "getAllAccessRules")
    @ApiResponse(responseCode = "200", description = "List of access rules matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.ACCESS_RULE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAllAccessRules(
            AccessRuleCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get AccessRules by criteria: {}", criteria);
        GenericResponse response = accessRuleService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count access rules by criteria", operationId = "countAccessRules")
    @ApiResponse(responseCode = "200", description = "The number of access rules matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.ACCESS_RULE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> countAccessRules(AccessRuleCriteria criteria) {
        log.debug("REST request to count AccessRules by criteria: {}", criteria);
        GenericResponse response = accessRuleService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get an access rule by ID", operationId = "getAccessRuleById")
    @ApiResponse(responseCode = "200", description = "The access rule with the specified ID")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the access rule with the given ID does not exist")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCESS_RULE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAccessRule(@PathVariable Long id) {
        log.debug("REST request to get AccessRule : {}", id);
        GenericResponse response = accessRuleService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete an access rule by ID", operationId = "deleteAccessRule")
    @ApiResponse(responseCode = "200", description = "The access rule has been successfully deleted")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the access rule with the given ID does not exist")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ACCESS_RULE, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> deleteAccessRule(@PathVariable Long id) {
        log.debug("REST request to delete AccessRule : {}", id);
        GenericResponse response = accessRuleService.delete(id);
        return ResponseEntity.ok(response);
    }
}

