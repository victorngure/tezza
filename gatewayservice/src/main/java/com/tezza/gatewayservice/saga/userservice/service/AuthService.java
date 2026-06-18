package com.tezza.gatewayservice.saga.userservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.security.ClientVerificationFilter;
import com.tezza.gatewayservice.saga.gatewayservice.service.DeviceService;
import com.tezza.gatewayservice.saga.userservice.controller.AuthController;
import com.tezza.gatewayservice.saga.userservice.dto.AuthRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.AuthResponseDTO;
import com.tezza.gatewayservice.saga.userservice.dto.OTPDTO;
import com.tezza.gatewayservice.saga.userservice.dto.PasswordResetRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.PasswordResetOtpVerificationDTO;
import com.tezza.gatewayservice.saga.userservice.dto.TokenIntrospectionDTO;
import com.tezza.gatewayservice.saga.userservice.dto.TokenIntrospectionRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.TotpEnableRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.TotpVerifyRequestDTO;
import com.tezza.gatewayservice.security.makerchecker.MakerChecker;
import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@Service
public class AuthService {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;
    private final ObjectMapper objectMapper;
    private final DeviceService deviceService;

    public AuthService(HttpUtility httpUtility, BaseUrl baseUrl, ObjectMapper objectMapper, DeviceService deviceService) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
        this.objectMapper = objectMapper;
        this.deviceService = deviceService;
    }

    public GenericResponse authenticate(@Valid AuthRequestDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH, request, GenericResponse.class);
    }

    public GenericResponse authenticateAdmin(@Valid AuthRequestDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH_ADMIN, request, GenericResponse.class);
    }

    public GenericResponse authenticate(@Valid AuthRequestDTO request, HttpServletRequest httpServletRequest) {
        GenericResponse response = authenticate(request);
        bindDeviceOwnerIfSuccessful(httpServletRequest, request.getUsername(), response);
        return response;
    }

    public GenericResponse authenticateAdmin(@Valid AuthRequestDTO request, HttpServletRequest httpServletRequest) {
        GenericResponse response = authenticateAdmin(request);
        bindDeviceOwnerIfSuccessful(httpServletRequest, request.getUsername(), response);
        return response;
    }

    public GenericResponse activate(@Valid OTPDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + "/activate", request, GenericResponse.class);
    }

    public GenericResponse resetPassword(@Valid AuthRequestDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + "/reset-password", request, GenericResponse.class);
    }

    public GenericResponse verifyPasswordResetOtp(@Valid PasswordResetOtpVerificationDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + "/reset-password/verify-otp", request, GenericResponse.class);
    }

    @MakerChecker(operationKey = OperationKeys.AUTH_RESET_PASSWORD, targetService = Constants.USER_SERVICE, apiRoute = "/api/auth/reset-password/complete")
    public Object completeResetPassword(PasswordResetRequestDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + "/reset-password/complete", request, GenericResponse.class);
    }

    public GenericResponse logout(String token) {
        if (token == null || token.isBlank()) {
            throw new BadRequestException("Authorization token is missing");
        }

        return httpUtility.sendSyncPostRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + UserServiceEndpoints.AUTH_LOGOUT,
                "",
                GenericResponse.class,
                Map.of("Authorization", "Bearer " + token)
        );
    }

    public void authenticateUser(String username, String pin) {
        log.info("Authenticating user: {}", username);
        AuthRequestDTO authRequest = new AuthRequestDTO();
        authRequest.setUsername(username);
        authRequest.setPassword(pin);

        GenericResponse response = authenticate(authRequest);
        AuthResponseDTO authResponse = response == null || response.getData() == null
                ? null
                : objectMapper.convertValue(response.getData(), AuthResponseDTO.class);

        if (response == null || response.getStatus() == null
                || !response.getStatus().equalsIgnoreCase("success")
                || authResponse == null
                || Boolean.TRUE.equals(authResponse.getTotpRequired())
                || authResponse.getToken() == null
                || authResponse.getToken().isBlank()) {
            log.error("User authentication failed for user: {}", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User authentication failed.");
        }
    }

    public TokenIntrospectionDTO introspectToken(String token) {
        TokenIntrospectionRequestDTO request = new TokenIntrospectionRequestDTO(token);
        GenericResponse response = httpUtility.sendSyncPostRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + UserServiceEndpoints.AUTH_TOKEN_INTROSPECT,
                request,
                GenericResponse.class
        );

        if (response == null || response.getData() == null) {
            throw new BadRequestException("Token introspection failed");
        }

        return objectMapper.convertValue(response.getData(), TokenIntrospectionDTO.class);
    }

    public GenericResponse setupTotp() {
        return httpUtility.sendSyncPostRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + UserServiceEndpoints.AUTH_TOTP_SETUP,
                "",
                GenericResponse.class
        );
    }

    public GenericResponse enableTotp(@Valid TotpEnableRequestDTO request) {
        return httpUtility.sendSyncPostRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + UserServiceEndpoints.AUTH_TOTP_ENABLE,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse verifyTotp(@Valid TotpVerifyRequestDTO request) {
        return httpUtility.sendSyncPostRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH + UserServiceEndpoints.AUTH_TOTP_VERIFY,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse verifyTotp(@Valid TotpVerifyRequestDTO request, HttpServletRequest httpServletRequest) {
        GenericResponse response = verifyTotp(request);
        bindDeviceOwnerIfSuccessful(httpServletRequest, null, response);
        return response;
    }

    private void bindDeviceOwnerIfSuccessful(HttpServletRequest httpServletRequest, String username, GenericResponse response) {
        if (httpServletRequest == null || response == null || response.getStatus() == null
                || !Constants.SUCCESS.equalsIgnoreCase(response.getStatus())) {
            return;
        }

        AuthResponseDTO authResponse = response.getData() == null
                ? null
                : objectMapper.convertValue(response.getData(), AuthResponseDTO.class);

        if (authResponse == null
                || Boolean.TRUE.equals(authResponse.getTotpRequired())
                || authResponse.getToken() == null
                || authResponse.getToken().isBlank()) {
            return;
        }

        String clientId = (String) httpServletRequest.getAttribute(ClientVerificationFilter.VERIFIED_CLIENT_ID_ATTR);
        String effectiveUsername = username != null && !username.isBlank() ? username : authResponse.getUsername();
        deviceService.bindDeviceOwner(clientId, effectiveUsername);
    }
}
