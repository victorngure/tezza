package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class OperationKeyService {

    public List<String> getOperationKeys() {
        List<String> operationKeys = new ArrayList<>();

        for (Field field : OperationKeys.class.getDeclaredFields()) {
            try {
                operationKeys.add((String) field.get(null));
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Failed to read operation key constant: " + field.getName(), e);
            }
        }

        Collections.sort(operationKeys);
        return operationKeys;
    }
}
