package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.dto.AuthRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.OTPDTO;
import com.tezza.gatewayservice.saga.userservice.dto.PasswordResetOtpVerificationDTO;
import com.tezza.gatewayservice.saga.userservice.dto.TotpEnableRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.TotpVerifyRequestDTO;
import com.tezza.gatewayservice.saga.userservice.service.AuthService;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.RetrieveToken;
import jakarta.servlet.http.HttpServletRequest;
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
@RequestMapping("api/auth")
@Tag(name = "Auth Controller", description = "Authentication operations")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(summary = "Authenticate a user", operationId = "authenticateUser")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "The authentication request", required = true, content = @Content(schema = @Schema(implementation = AuthRequestDTO.class)))
    @ApiResponse(responseCode = "200", description = "The authenticated user")
    @ApiResponse(responseCode = "400", description = "Bad Request if the request is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PostMapping("")
    public ResponseEntity<?> auth(@Valid @RequestBody AuthRequestDTO request, HttpServletRequest httpServletRequest) {
        log.debug("Authenticating user: {}", request.getUsername());
        GenericResponse response = authService.authenticate(request, httpServletRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/admin")
    public ResponseEntity<?> authAdmin(@Valid @RequestBody AuthRequestDTO request, HttpServletRequest httpServletRequest) {
        log.debug("Authenticating admin user: {}", request.getUsername());
        GenericResponse response = authService.authenticateAdmin(request, httpServletRequest);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Activate a user account",
            operationId = "activateUserAccount"
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The OTP verification request",
            required = true,
            content = @Content(schema = @Schema(implementation = OTPDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "User account successfully activated")
    @ApiResponse(responseCode = "400", description = "Bad Request if the OTP is invalid or request is malformed")
    @ApiResponse(responseCode = "401", description = "Unauthorized if activation cannot proceed due to invalid credentials")
    @PostMapping("/activate")
    public ResponseEntity<?> activate(@Valid @RequestBody OTPDTO otpDTO) {
        log.debug("REST request to activate User Account : {}", otpDTO.getPhoneNumber());
        GenericResponse response = authService.activate(otpDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Reset user password", operationId = "resetUserPassword")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The reset password request",
            required = true,
            content = @Content(schema = @Schema(implementation = AuthRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Password reset successful")
    @ApiResponse(responseCode = "400", description = "Bad Request if payload is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@Valid @RequestBody AuthRequestDTO request) {
        log.info("Received password reset request for username: {}", request.getUsername());
        GenericResponse response = authService.resetPassword(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/reset-password/verify-otp")
    public ResponseEntity<?> verifyPasswordResetOtp(@RequestBody PasswordResetOtpVerificationDTO request) {
        GenericResponse response = authService.verifyPasswordResetOtp(request);
        return ResponseEntity.ok(response);
    }

//    @PostMapping("/reset-password/complete")
//    @ModulePermission(module = ApplicationModules.PASSWORD_RESET_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
//    @MakerChecker(operationKey = OperationKeys.AUTH_RESET_PASSWORD, targetService = Constants.USER_SERVICE)
//    public ResponseEntity<?> completeResetPassword(@RequestBody PasswordResetRequestDTO request) {
//        Object response = authService.completeResetPassword(request);
//        if (response instanceof ResponseEntity<?> responseEntity) {
//            return responseEntity;
//        }
//        return ResponseEntity.ok(response);
//    }

    @Operation(summary = "Logout authenticated user", operationId = "logoutUser")
    @ApiResponse(responseCode = "200", description = "Logout successful")
    @ApiResponse(responseCode = "400", description = "Bad Request if token is missing")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        String token = RetrieveToken.getToken(request);
        if (token == null || token.isBlank()) {
            throw new BadRequestException("Authorization token is missing");
        }

        GenericResponse response = authService.logout(token);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/totp/setup")
    public ResponseEntity<?> setupTotp() {
        GenericResponse response = authService.setupTotp();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/totp/enable")
    public ResponseEntity<?> enableTotp(@Valid @RequestBody TotpEnableRequestDTO request) {
        GenericResponse response = authService.enableTotp(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/totp/verify")
    public ResponseEntity<?> verifyTotp(@Valid @RequestBody TotpVerifyRequestDTO request, HttpServletRequest httpServletRequest) {
        GenericResponse response = authService.verifyTotp(request, httpServletRequest);
        return ResponseEntity.ok(response);
    }
}
