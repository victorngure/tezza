package com.tezza.userservice.controller;

import com.tezza.userservice.dto.OTPDTO;
import com.tezza.userservice.service.OtpService;
import com.tezza.userservice.shared.generic.GenericResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/otp")
public class OTPController {
    private static final Logger log = LoggerFactory.getLogger(OTPController.class);

    private final OtpService otpService;

    public OTPController(OtpService otpService) {
        this.otpService = otpService;
    }

    @PostMapping("")
    public ResponseEntity<?> save(@Valid @RequestBody OTPDTO otpDto) {
        log.debug("REST request for otp User : {}", otpDto.getPhoneNumber());
        otpService.save(otpDto);
        return ResponseEntity.ok(GenericResponse.success("OTP Requested Successfully.", null));
    }
}
