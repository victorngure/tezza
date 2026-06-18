package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.UserCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.security.makerchecker.MakerChecker;
import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import com.mwananchigo.gatewayservice.security.moduleSecurity.*;
import com.tezza.gatewayservice.security.moduleSecurity.*;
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

@RestController
@RequestMapping("api/users")
@Tag(name = "User Controller", description = "User operations")
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Create a new user", operationId = "createUser")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The user creation request containing user details",
            required = true,
            content = @Content(schema = @Schema(implementation = UserDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The user has been successfully created")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided user data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody UserDTO userDTO, @RequestParam(name = "channel", required = false) String channel) {
        log.debug("REST request to save User : {}", userDTO);
        GenericResponse response = userService.save(userDTO, channel);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Create an admin user", operationId = "createAdmin")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The user creation request containing user details",
            required = true,
            content = @Content(schema = @Schema(implementation = UserDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The user has been successfully created")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided user data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("/admin")
    @ModulePermission(module = ApplicationModules.USER, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    @MakerChecker(operationKey = OperationKeys.USER_CREATE_ADMIN, targetService = Constants.USER_SERVICE)
    public ResponseEntity<?> saveAdmin(@RequestBody UserDTO userDTO) {
        log.debug("REST request to save User : {}", userDTO);
        GenericResponse response = userService.saveAdmin(userDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing user", operationId = "updateUser")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The user update request containing updated user details",
            required = true,
            content = @Content(schema = @Schema(implementation = UserDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The user has been successfully updated")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided user data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the user with the given ID does not exist")
    @PutMapping("/{id}/details")
    @ModulePermission(module = ApplicationModules.USER, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> updateDetails(
            @PathVariable Long id,
            @RequestBody UserDTO userDTO
    ) {
        log.debug("REST request to update user details : {}", id);
        GenericResponse response = userService.updateDetails(id, userDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/unblock")
    @ModulePermission(module = ApplicationModules.USER, action = UpdateUserActions.UNBLOCK, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> unblock(@PathVariable Long id) {
        log.debug("REST request to unblock User : {}", id);
        GenericResponse response = userService.unblock(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/loan-application")
    @ModulePermission(module = ApplicationModules.USER, action = UpdateUserActions.UPDATE_LOAN_APPLICATION, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> updateCanApplyLoan(@PathVariable Long id, @RequestBody UserDTO request) {
        log.debug("REST request to update canApplyLoan User : {}", id);
        GenericResponse response = userService.updateCanApplyLoan(id, request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/activation")
    @ModulePermission(module = ApplicationModules.USER, action = UpdateUserActions.UPDATE_ACTIVATION, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> updateActivation(@PathVariable Long id, @RequestBody UserDTO request) {
        log.debug("REST request to update activation User : {}", id);
        GenericResponse response = userService.updateActivationStatus(id, request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/deactivation")
    @ModulePermission(module = ApplicationModules.USER, action = UpdateUserActions.UPDATE_DEACTIVATION, scopes = {ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> deactivateUser() {
        log.debug("REST request to deactivate authenticated user");
        GenericResponse response = userService.deactivateUser();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/password")
    @ModulePermission(module = ApplicationModules.USER, action = UpdateUserActions.UPDATE_PASSWORD, scopes = {ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> updatePassword(@PathVariable Long id, @RequestBody UserDTO request) {
        log.debug("REST request to update password/resetPassword User : {}", id);
        GenericResponse response = userService.updatePassword(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get users by criteria", operationId = "getAllUsers")
    @ApiResponse(responseCode = "200", description = "List of users matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.USER, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            UserCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Users by criteria: {}", criteria);
        GenericResponse response =  userService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count users by criteria", operationId = "countUsers")
    @ApiResponse(responseCode = "200", description = "The number of users matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.USER, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(UserCriteria criteria) {
        log.debug("REST request to count users by criteria: {}", criteria);
        GenericResponse response = userService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a user by ID", operationId = "getUserById")
    @ApiResponse(responseCode = "200", description = "The user with the specified ID")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the user with the given ID does not exist")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.USER, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getSingle(@PathVariable Long id) {
        log.debug("REST request to get User : {}", id);
        GenericResponse response = userService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a user by ID", operationId = "deleteUser")
    @ApiResponse(responseCode = "200", description = "The user has been successfully deleted")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the user with the given ID does not exist")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.USER, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        log.debug("REST request to delete User : {}", id);
        GenericResponse response = userService.delete(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{nationalId}/profile")
    @ModulePermission(module = ApplicationModules.USER, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getUserProfile(@PathVariable String nationalId) {
        log.info("REST request to get user profile for national ID: {}", nationalId);

        GenericResponse response = userService.getUserProfile(nationalId);
        return ResponseEntity.ok(response);
    }
}
