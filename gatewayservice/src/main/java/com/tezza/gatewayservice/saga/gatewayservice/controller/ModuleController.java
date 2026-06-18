package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.tezza.gatewayservice.saga.gatewayservice.dto.ModulePermissionDTO;
import com.tezza.gatewayservice.saga.gatewayservice.service.ModuleService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/modules")
@Tag(name = "Module Controller", description = "Module operations")
public class ModuleController {
    private static final Logger log = LoggerFactory.getLogger(ModuleController.class);

    private final ModuleService moduleService;

    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    @GetMapping("")
    @ModulePermission(module = ApplicationModules.MODULE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getOperationTypes() {
        List<ModulePermissionDTO> modulePermissionDTOS = moduleService.getModulePermissions();
        return ResponseEntity.ok(GenericResponse.success("Token retrieved successfully.", modulePermissionDTOS));
    }
}
