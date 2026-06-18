package com.tezza.gatewayservice.shared.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.validation.constraints.NotNull;
import lombok.experimental.UtilityClass;
import org.springframework.data.domain.Pageable;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@UtilityClass
public class RequestUtils {
    public static @NotNull Map<String, Object> getStringObjectHashMap(Object criteria, Pageable pageable) {
        HashMap<String, Object> queryParams = new HashMap<>();

        if(pageable.isPaged()) {
            queryParams.put("page", pageable.getPageNumber());
            queryParams.put("size", pageable.getPageSize());
            queryParams.put("sort", pageable.getSort().stream()
                    .map(order -> order.getProperty() + "," + order.getDirection().name().toLowerCase())
                    .collect(Collectors.joining(",")));
        }

        if (criteria != null) {
            ObjectMapper objectMapper = new ObjectMapper();

            objectMapper.registerModule(new JavaTimeModule());
            objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);

            Map<String, Object> criteriaMap = objectMapper.convertValue(criteria, new TypeReference<>() {
            });
            criteriaMap.forEach((key, value) -> {
                if (value instanceof Map) {
                    ((Map<?, ?>) value).forEach((subKey, subValue) -> {
                        if (subValue != null) {
                            queryParams.put(key + "." + subKey, subValue);
                        }
                    });
                } else if (value != null) {
                    queryParams.put(key, value);
                }
            });
        }

        return queryParams;
    }
}
