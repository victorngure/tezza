package com.tezza.gatewayservice.security.makerchecker;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerRequestDTO;
import com.tezza.gatewayservice.saga.gatewayservice.mapper.MakerCheckerRequestMapper;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import com.tezza.gatewayservice.saga.gatewayservice.service.MakerCheckerWorkflowService;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class MakerCheckerInterceptionService {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerInterceptionService.class);

    private final MakerCheckerWorkflowService makerCheckerWorkflowService;
    private final MakerCheckerRequestMapper makerCheckerRequestMapper;
    private final ObjectMapper objectMapper;

    public MakerCheckerInterceptionService(MakerCheckerWorkflowService makerCheckerWorkflowService,
                                           MakerCheckerRequestMapper makerCheckerRequestMapper,
                                           ObjectMapper objectMapper) {
        this.makerCheckerWorkflowService = makerCheckerWorkflowService;
        this.makerCheckerRequestMapper = makerCheckerRequestMapper;
        this.objectMapper = objectMapper;
    }

    public Object interceptOrProceed(ProceedingJoinPoint joinPoint, MakerChecker makerChecker) throws Throwable {
        String requestBody = serializeArguments(joinPoint);
        String requestHash = generateRequestHash(makerChecker.operationKey(), requestBody);
        HttpServletRequest currentRequest = getCurrentRequest();
        String apiRoute = StringUtils.hasText(makerChecker.apiRoute())
                ? makerChecker.apiRoute()
                : currentRequest.getRequestURI();

        MakerCheckerRequest request = makerCheckerWorkflowService.createOrGetPendingRequest(
                makerChecker.operationKey(),
                apiRoute,
                makerChecker.targetService(),
                currentRequest.getMethod(),
                requestBody,
                requestHash
        );

        if (request == null) {
            return joinPoint.proceed();
        }

        MakerCheckerRequestDTO responseBody = makerCheckerRequestMapper.toDto(request);
        GenericResponse<MakerCheckerRequestDTO> response = new GenericResponse<>(
                HttpStatus.ACCEPTED.value(),
                "success",
                "Request submitted for approval.",
                responseBody
        );

        return ResponseEntity.accepted().body(response);
    }

    private HttpServletRequest getCurrentRequest() {
        RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
        if (attributes instanceof ServletRequestAttributes servletRequestAttributes) {
            return servletRequestAttributes.getRequest();
        }

        throw new BadRequestException("Unable to resolve current HTTP request for maker checker.");
    }

    private String serializeArguments(ProceedingJoinPoint joinPoint) {
        try {
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            String[] parameterNames = signature.getParameterNames();
            Object[] args = joinPoint.getArgs();

            Map<String, Object> payload = new LinkedHashMap<>();
            Object singlePayload = null;
            Integer singlePayloadIndex = null;
            for (int i = 0; i < args.length; i++) {
                Object arg = args[i];
                if (arg == null || isInfrastructureArgument(arg)) {
                    continue;
                }

                if (singlePayload == null && payload.isEmpty()) {
                    singlePayload = arg;
                    singlePayloadIndex = i;
                } else {
                    if (singlePayload != null) {
                        payload.put(resolveParameterName(parameterNames, singlePayloadIndex), singlePayload);
                        singlePayload = null;
                        singlePayloadIndex = null;
                    }
                    String key = resolveParameterName(parameterNames, i);
                    payload.put(key, arg);
                }
            }

            if (singlePayload != null) {
                return objectMapper.writeValueAsString(singlePayload);
            }

            return objectMapper.writeValueAsString(payload);
        } catch (Exception e) {
            throw new BadRequestException("Unable to serialize request for maker checker.");
        }
    }

    private String resolveParameterName(String[] parameterNames, int index) {
        return parameterNames != null && parameterNames.length > index ? parameterNames[index] : "arg" + index;
    }

    private String generateRequestHash(String operationKey, String requestBody) {
        try {
            String username = SecurityUtils.getCurrentUserLogin().orElse("anonymous");
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest((operationKey + "|" + username + "|" + requestBody).getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new BadRequestException("Unable to generate maker checker request hash.");
        }
    }

    private boolean isInfrastructureArgument(Object arg) {
        String className = arg.getClass().getName();
        return className.startsWith("jakarta.servlet.")
                || className.startsWith("org.springframework.validation.")
                || className.startsWith("org.springframework.data.domain.");
    }
}
