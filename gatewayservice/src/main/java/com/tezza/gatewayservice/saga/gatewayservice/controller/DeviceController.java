package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.DeviceCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.service.DeviceService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/devices")
@Tag(name = "Device Controller", description = "Device operations")
public class DeviceController {
    private static final Logger log = LoggerFactory.getLogger(DeviceController.class);

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @Operation(summary = "Get devices by criteria", operationId = "getAllDevices")
    @ApiResponse(responseCode = "200", description = "List of devices matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.DEVICE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(DeviceCriteria criteria, @ParameterObject Pageable pageable) {
        log.debug("REST request to get Devices by criteria: {}", criteria);
        GenericResponse response = deviceService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a device by ID", operationId = "getDeviceById")
    @ApiResponse(responseCode = "200", description = "The device with the specified ID")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the device with the given ID does not exist")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.DEVICE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        log.debug("REST request to get Device : {}", id);
        GenericResponse response = deviceService.findOne(id);
        return ResponseEntity.ok(response);
    }
}
