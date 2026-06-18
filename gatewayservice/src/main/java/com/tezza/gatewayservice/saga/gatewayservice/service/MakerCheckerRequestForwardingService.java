package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
public class MakerCheckerRequestForwardingService {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerRequestForwardingService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;
    private final ObjectMapper objectMapper;

    public MakerCheckerRequestForwardingService(
            BaseUrl baseUrl,
            HttpUtility httpUtility,
            ObjectMapper objectMapper) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
        this.objectMapper = objectMapper;
    }

    public GenericResponse forward(MakerCheckerRequest request) {
        String targetBaseUrl = resolveTargetBaseUrl(request.getTargetService());
        String url = buildTargetUrl(targetBaseUrl, request.getApiRoute());
        Map<String, Object> requestBody = jsonStringToMap(request.getRequestBody());

        GenericResponse executionResponse = switch (request.getHttpMethod()) {
            case Constants.HTTP_POST -> httpUtility.sendSyncPostRequest(url, requestBody, GenericResponse.class);
            case Constants.HTTP_PUT -> httpUtility.sendSyncPutRequest(url, requestBody, GenericResponse.class);
            case Constants.HTTP_PATCH -> httpUtility.sendSyncPatchRequest(url, requestBody, GenericResponse.class);
            case Constants.HTTP_DELETE -> httpUtility.sendSyncDeleteRequest(url, GenericResponse.class);
            default -> throw new BadRequestException("Unsupported maker checker http method: " + request.getHttpMethod());
        };

        log.info("Forwarded maker checker request {} to {} with response status {}",
                request.getId(),
                url,
                executionResponse != null ? executionResponse.getStatus() : "null");

        return executionResponse;
    }

    private String resolveTargetBaseUrl(String targetService) {
        return switch (targetService) {
            case Constants.USER_SERVICE -> baseUrl.userServiceBaseUrl();
            case Constants.PRODUCT_SERVICE -> baseUrl.productServiceBaseUrl();
            case Constants.COMMUNICATION_SERVICE -> baseUrl.communicationServiceBaseUrl();
            case Constants.LOAN_SERVICE -> baseUrl.loanServiceBaseUrl();
            case Constants.CREDIT_SERVICE -> baseUrl.creditServiceBaseUrl();
            case Constants.DISPATCHER_SERVICE -> baseUrl.dispatcherUrl();
            default -> throw new BadRequestException("Unsupported maker checker target service: " + targetService);
        };
    }

    private String buildTargetUrl(String base, String apiRoute) {
        String normalizedBase = base.endsWith("/") ? base.substring(0, base.length() - 1) : base;
        String normalizedRoute = apiRoute.startsWith("/") ? apiRoute : "/" + apiRoute;
        return normalizedBase + normalizedRoute;
    }

    private Map<String, Object> jsonStringToMap(String jsonString) {
        if (jsonString == null || jsonString.isBlank()) {
            return new HashMap<>();
        }

        try {
            return objectMapper.readValue(jsonString, new TypeReference<>() {});
        } catch (IOException e) {
            throw new BadRequestException("Failed to parse maker checker request body");
        }
    }
}
