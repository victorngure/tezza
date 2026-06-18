package com.tezza.gatewayservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.saga.gatewayservice.model.Device;
import com.tezza.gatewayservice.saga.gatewayservice.service.DeviceService;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

@Component
public class ClientVerificationFilter extends OncePerRequestFilter {
    public static final String CLIENT_ID_HEADER = "X-Client-Id";
    public static final String CLIENT_TOKEN_HEADER = "X-Client-Token";
    public static final String VERIFIED_DEVICE_ATTR = "verifiedDevice";
    public static final String VERIFIED_CLIENT_ID_ATTR = "verifiedClientId";

    private static final Set<String> EXCLUDED_PATHS = Set.of(
            "/api/init",
            "/api/ussd",
            "/api/ussd/test",
            "/api/otp",
            "/api/b2c-transactions/results",
            "/api/c2b-transactions",
            "/api/c2b-transactions/results",
            "/api/account-balance-requests/results",
            "/api/messages/results"
    );

    private final DeviceService deviceService;
    private final ObjectMapper objectMapper;

    public ClientVerificationFilter(DeviceService deviceService, ObjectMapper objectMapper) {
        this.deviceService = deviceService;
        this.objectMapper = objectMapper;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        return "OPTIONS".equalsIgnoreCase(request.getMethod())
                || EXCLUDED_PATHS.contains(requestUri)
                || requestUri.startsWith("/swagger-ui")
                || requestUri.startsWith("/v3/api-docs")
                || requestUri.equals("/swagger-ui.html");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String clientId = request.getHeader(CLIENT_ID_HEADER);
        String clientToken = request.getHeader(CLIENT_TOKEN_HEADER);

        if (clientId == null || clientId.isBlank() || clientToken == null || clientToken.isBlank()) {
            writeError(response, HttpStatus.UNAUTHORIZED, "Client credentials are required.");
            return;
        }

        Device device = deviceService.verifyClientCredentials(clientId, clientToken).orElse(null);
        if (device == null) {
            writeError(response, HttpStatus.UNAUTHORIZED, "Invalid client credentials.");
            return;
        }

        if (Constants.REVOKED.equalsIgnoreCase(device.getStatus())) {
            writeError(response, HttpStatus.FORBIDDEN, "Device has been revoked.");
            return;
        }

        request.setAttribute(VERIFIED_DEVICE_ATTR, device);
        request.setAttribute(VERIFIED_CLIENT_ID_ATTR, device.getClientId());
        filterChain.doFilter(request, response);
    }

    private void writeError(HttpServletResponse response, HttpStatus status, String message) throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        objectMapper.writeValue(
                response.getOutputStream(),
                GenericResponse.error(status, message, null)
        );
    }
}
