package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MetabaseDTO;
import com.tezza.gatewayservice.saga.gatewayservice.service.MetabaseService;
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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/metabase")
@Tag(name = "Metabase Controller", description = "Metabase operations")
public class MetabaseController {
    private final Logger log = LoggerFactory.getLogger(MetabaseController.class);

    private final MetabaseService metabaseService;

    public  MetabaseController(MetabaseService metabaseService) {
        this.metabaseService = metabaseService;
    }

    @Operation(summary = "Get metabase token")
    @io.swagger.v3.oas.annotations.parameters.RequestBody( description = "The metabase token", required = true, content = @Content(schema = @Schema(implementation = MetabaseDTO.class)))
    @ApiResponse(responseCode = "200", description = "Metabase token retrieved", content = @Content(schema = @Schema(implementation = GenericResponse.class)))
    @GetMapping("/token")
    @ModulePermission(module = ApplicationModules.METABASE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getToken()  throws JsonProcessingException {
        log.info("REST request to get metabase token");

        MetabaseDTO metabaseTokenDTO = metabaseService.getToken();
        return ResponseEntity.ok(GenericResponse.success(null, metabaseTokenDTO));
    }
}
