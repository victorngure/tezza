package com.tezza.userservice.controller;

import com.tezza.userservice.dto.AuthRequestDTO;
import com.tezza.userservice.dto.AuthResponseDTO;
import com.tezza.userservice.dto.OTPDTO;
import com.tezza.userservice.dto.PasswordResetRequestDTO;
import com.tezza.userservice.dto.PasswordResetOtpVerificationDTO;
import com.tezza.userservice.dto.TokenIntrospectionDTO;
import com.tezza.userservice.dto.TokenIntrospectionRequestDTO;
import com.tezza.userservice.dto.TotpEnableRequestDTO;
import com.tezza.userservice.dto.TotpVerifyRequestDTO;
import com.tezza.userservice.service.AuthService;
import com.tezza.userservice.security.JwtUtil;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.util.RetrieveToken;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthService authService, JwtUtil jwtUtil) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("")
    public ResponseEntity<?> auth(@Valid @RequestBody AuthRequestDTO request) {
        log.debug("REST request to authenticate User : {}", request.getUsername());

        ResponseEntity<?> response = authService.authenticate(request);
        Object responseBody = response.getBody();
        String message = "Authentication successful.";

        if (responseBody instanceof AuthResponseDTO authResponse
                && "TOTP_REQUIRED".equals(authResponse.getStatus())) {
            message = "TOTP verification required.";
        }

        return ResponseEntity.ok(GenericResponse.success(message, responseBody));
    }

    @PostMapping("/admin")
    public ResponseEntity<?> authAdmin(@Valid @RequestBody AuthRequestDTO request) {
        log.debug("REST request to authenticate Admin User : {}", request.getUsername());

        ResponseEntity<?> response = authService.authenticateAdmin(request);
        Object responseBody = response.getBody();
        String message = "Authentication successful.";

        if (responseBody instanceof AuthResponseDTO authResponse
                && Constants.TOTP_REQUIRED.equals(authResponse.getStatus())) {
            message = "TOTP verification required.";
        }

        return ResponseEntity.ok(GenericResponse.success(message, responseBody));
    }

    @PostMapping("/activate")
    public ResponseEntity<?> activate(@Valid @RequestBody OTPDTO otpDTO) {
        log.debug("REST request to activate User Account : {}", otpDTO.getPhoneNumber());

        ResponseEntity<?> response = authService.activate(otpDTO);
        return ResponseEntity.ok(GenericResponse.success("Activation successful", response.getBody()));
    }

    @PostMapping("/reset-password/verify-otp")
    public ResponseEntity<?> verifyPasswordResetOtp(@RequestBody PasswordResetOtpVerificationDTO request) {
        ResponseEntity<?> response = authService.verifyPasswordResetOtp(request);
        return ResponseEntity.ok(GenericResponse.success("OTP verified successfully.", null));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> activate(@Valid @RequestBody AuthRequestDTO request) {
        log.info("Received password reset request for username: {}", request.getUsername());

        ResponseEntity<?> response = authService.resetPassword(request);
        return ResponseEntity.ok(GenericResponse.success("Request successful", response.getBody()));
    }

    @PostMapping("/reset-password/complete")
    public ResponseEntity<?> completeResetPassword(@RequestBody PasswordResetRequestDTO request) {
        ResponseEntity<?> response = authService.completeResetPassword(request);
        return ResponseEntity.ok(GenericResponse.success("Request successful", response.getBody()));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        String token = RetrieveToken.getToken(request);
        if (token == null || token.isBlank()) {
            throw new BadRequestException("Authorization token is missing");
        }

        ResponseEntity<?> response = authService.logout(token);
        return ResponseEntity.ok(GenericResponse.success("Logout successful", response.getBody()));
    }

    @PostMapping("/token-introspect")
    public ResponseEntity<?> introspectToken(@Valid @RequestBody TokenIntrospectionRequestDTO request) {
        TokenIntrospectionDTO response = authService.introspectToken(request.getToken());
        return ResponseEntity.ok(GenericResponse.success("Token introspected successfully.", response));
    }

    @PostMapping("/totp/setup")
    public ResponseEntity<?> setupTotp(HttpServletRequest request) {
        Long userId = getUserIdFromToken(request);
        ResponseEntity<?> response = authService.setupTotp(userId);
        return ResponseEntity.ok(GenericResponse.success("TOTP setup initialized successfully.", response.getBody()));
    }

    @PostMapping("/totp/enable")
    public ResponseEntity<?> enableTotp(
            @RequestBody TotpEnableRequestDTO requestBody,
            HttpServletRequest request
    ) {
        Long userId = getUserIdFromToken(request);
        ResponseEntity<?> response = authService.enableTotp(userId, requestBody);
        return ResponseEntity.ok(GenericResponse.success("TOTP enabled successfully.", response.getBody()));
    }

    @PostMapping("/totp/verify")
    public ResponseEntity<?> verifyTotp(
            @RequestBody TotpVerifyRequestDTO requestBody,
            HttpServletRequest request
    ) {
        Long userId = getUserIdFromToken(request);
        ResponseEntity<?> response = authService.verifyTotp(userId, requestBody);
        return ResponseEntity.ok(GenericResponse.success("TOTP verified successfully.", response.getBody()));
    }

    private Long getUserIdFromToken(HttpServletRequest request) {
        String token = RetrieveToken.getToken(request);
        if (token == null || token.isBlank()) {
            throw new BadRequestException("Authorization token is missing");
        }

        Long userId = jwtUtil.getUserIdFromToken(token);
        if (userId == null) {
            throw new BadRequestException("Invalid token: cannot extract user ID");
        }

        return userId;
    }
}
