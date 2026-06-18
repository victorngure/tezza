package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.tezza.gatewayservice.saga.gatewayservice.dto.InitRequestDTO;
import com.tezza.gatewayservice.saga.gatewayservice.service.InitService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/init")
@Tag(name = "Init Controller", description = "Application initialization operations")
public class InitController {
    private static final Logger log = LoggerFactory.getLogger(InitController.class);

    private final InitService initService;

    public InitController(InitService initService) {
        this.initService = initService;
    }

    @Operation(summary = "Initialize application device", operationId = "initializeApplication")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The application initialization request",
            required = true,
            content = @Content(schema = @Schema(implementation = InitRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Initialization successful")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided initialization data is invalid")
    @ApiResponse(responseCode = "426", description = "Upgrade Required if the minimum supported build is not met")
    @PostMapping("")
    public ResponseEntity<?> initialize(@RequestBody InitRequestDTO request, HttpServletRequest httpServletRequest) {
        log.debug("REST request to initialize device : {}", request.getDeviceId());
        String clientIpAddress = resolveIp(httpServletRequest);
        GenericResponse response = initService.initialize(request, clientIpAddress);
        return ResponseEntity.status(response.getResponseCode()).body(response);
    }

    private String resolveIp(HttpServletRequest request) {
        for (String header : new String[]{"X-Forwarded-For", "X-Real-IP", "Forwarded"}) {
            String ip = request.getHeader(header);
            if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
                return ip.split(",")[0].trim();
            }
        }
        return request.getRemoteAddr();
    }
}
