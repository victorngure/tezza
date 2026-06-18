package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.dto.OTPDTO;
import com.tezza.gatewayservice.saga.userservice.service.OtpService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/otp")
@Tag(name = "OTP Controller", description = "OTP operations")
public class OtpController {
    private static final Logger log = LoggerFactory.getLogger(OtpController.class);

    private final OtpService otpService;

    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    @Operation(summary = "Request an OTP for user verification",operationId = "requestOtp")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The OTP request containing phone number and other details",
            required = true,
            content = @Content(schema = @Schema(implementation = OTPDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "OTP requested successfully")
    @ApiResponse(responseCode = "400", description = "Bad Request if the OTP request is invalid")
    @PostMapping("")
    public ResponseEntity<?> save(@Valid @RequestBody OTPDTO otpDto) {
        log.debug("REST request to save User : {}", otpDto);
        GenericResponse response = otpService.save(otpDto);
        return ResponseEntity.ok(response);
    }
}
