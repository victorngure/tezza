package com.tezza.gatewayservice.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Optional;

@Component
public class AuditUsernameResolver {
    public static final String ANONYMOUS_USER = "anonymousUser";

    private static final String USERNAME = "username";

    private final ObjectMapper objectMapper;

    public AuditUsernameResolver(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public String resolve() {
        Optional<String> username = resolveFromAuthentication();
        if (username.isPresent()) {
            return username.get();
        }

        username = resolveFromRequestBody();
        if (username.isPresent()) {
            return username.get();
        }

        username = resolveFromRequestParam();
        return username.orElse(ANONYMOUS_USER);
    }

    private Optional<String> resolveFromAuthentication() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return Optional.empty();
        }

        return Optional.ofNullable(auth.getName()).filter(StringUtils::hasText);
    }

    private Optional<String> resolveFromRequestBody() {
        return currentRequest()
                .flatMap(this::extractUsernameFromBody);
    }

    private Optional<String> resolveFromRequestParam() {
        return currentRequest()
                .map(request -> request.getParameter(USERNAME))
                .filter(StringUtils::hasText);
    }

    private Optional<HttpServletRequest> currentRequest() {
        RequestAttributes attributes = RequestContextHolder.getRequestAttributes();

        if (attributes instanceof ServletRequestAttributes) {
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) attributes;
            return Optional.of(servletRequestAttributes.getRequest());
        }

        return Optional.empty();
    }

    private Optional<String> extractUsernameFromBody(HttpServletRequest request) {
        if (!(request instanceof ContentCachingRequestWrapper)) {
            return Optional.empty();
        }

        ContentCachingRequestWrapper wrapper = (ContentCachingRequestWrapper) request;

        byte[] body = wrapper.getContentAsByteArray();
        if (body.length == 0) {
            return Optional.empty();
        }

        try {
            Charset charset = wrapper.getCharacterEncoding() == null
                    ? StandardCharsets.UTF_8
                    : Charset.forName(wrapper.getCharacterEncoding());
            JsonNode root = objectMapper.readTree(new String(body, charset));
            return findUsername(root);
        } catch (Exception ignored) {
            return Optional.empty();
        }
    }

    private Optional<String> findUsername(JsonNode node) {
        if (node == null) {
            return Optional.empty();
        }

        if (node.isObject()) {
            JsonNode usernameNode = node.get(USERNAME);
            if (usernameNode != null && usernameNode.isTextual() && StringUtils.hasText(usernameNode.asText())) {
                return Optional.of(usernameNode.asText());
            }

            Iterator<JsonNode> fields = node.elements();
            while (fields.hasNext()) {
                Optional<String> nested = findUsername(fields.next());
                if (nested.isPresent()) {
                    return nested;
                }
            }
        } else if (node.isArray()) {
            for (JsonNode child : node) {
                Optional<String> nested = findUsername(child);
                if (nested.isPresent()) {
                    return nested;
                }
            }
        }

        return Optional.empty();
    }
}
