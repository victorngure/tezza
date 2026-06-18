package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.RoleCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.RoleDTO;
import com.tezza.gatewayservice.saga.userservice.service.RoleService;
import com.tezza.gatewayservice.security.makerchecker.MakerChecker;
import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import com.tezza.gatewayservice.shared.constants.Constants;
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
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/roles")
@Tag(name = "Role Controller", description = "Role operations")
public class RoleController {
    private static final Logger log = LoggerFactory.getLogger(RoleController.class);

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @Operation(summary = "Create a new role", operationId = "createRole")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The role creation request containing role details",
            required = true,
            content = @Content(schema = @Schema(implementation = RoleDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The role has been successfully created")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided role data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.ROLE, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    @MakerChecker(operationKey = OperationKeys.ROLE_CREATE, targetService = Constants.USER_SERVICE)
    public ResponseEntity<?> createRole(@RequestBody RoleDTO roleDTO) {
        log.debug("REST request to save Role : {}", roleDTO);
        GenericResponse response = roleService.save(roleDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing role", operationId = "updateRole")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The role update request containing updated role details",
            required = true,
            content = @Content(schema = @Schema(implementation = RoleDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The role has been successfully updated")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided role data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the role with the given ID does not exist")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ROLE, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> updateRole(
            @PathVariable Long id,
            @RequestBody RoleDTO roleDTO
    ) {
        log.debug("REST request to update Role : {}", id);
        GenericResponse response = roleService.update(id, roleDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get roles by criteria", operationId = "getAllRoles")
    @ApiResponse(responseCode = "200", description = "List of roles matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.ROLE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAllRoles(
            RoleCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Roles by criteria: {}", criteria);
        GenericResponse response = roleService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count roles by criteria", operationId = "countRoles")
    @ApiResponse(responseCode = "200", description = "The number of roles matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.ROLE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> countRoles(RoleCriteria criteria) {
        log.debug("REST request to count Roles by criteria: {}", criteria);
        GenericResponse response = roleService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a role by ID", operationId = "getRoleById")
    @ApiResponse(responseCode = "200", description = "The role with the specified ID")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the role with the given ID does not exist")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ROLE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getRole(@PathVariable Long id) {
        log.debug("REST request to get Role : {}", id);
        GenericResponse response = roleService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a role by ID", operationId = "deleteRole")
    @ApiResponse(responseCode = "200", description = "The role has been successfully deleted")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the role with the given ID does not exist")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.ROLE, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> deleteRole(@PathVariable Long id) {
        log.debug("REST request to delete Role : {}", id);
        GenericResponse response = roleService.delete(id);
        return ResponseEntity.ok(response);
    }
}