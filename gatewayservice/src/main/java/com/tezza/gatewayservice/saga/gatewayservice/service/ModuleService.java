package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.dto.ModulePermissionDTO;
import com.tezza.gatewayservice.security.makerchecker.MakerCheckerActions;
import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.UpdateUserActions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Service
public class ModuleService {
    private static final Logger log = LoggerFactory.getLogger(ModuleService.class);

    public static List<ModulePermissionDTO> getModulePermissions() {
        List<String> allModules = new ArrayList<>();
        List<String> allActions = new ArrayList<>();
        List<String> allScopes = new ArrayList<>();
        List<String> makerCheckerActions = new ArrayList<>();
        List<String> updateUserActions = new ArrayList<>();

        for (Field field : ApplicationModules.class.getDeclaredFields()) {
            try {
                allModules.add((String) field.get(null));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        for (Field field : ApplicationActions.class.getDeclaredFields()) {
            try {
                allActions.add((String) field.get(null));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        for (Field field : ApplicationScopes.class.getDeclaredFields()) {
            try {
                allScopes.add((String) field.get(null));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        for (Field field : OperationKeys.class.getDeclaredFields()) {
            try {
                makerCheckerActions.add(MakerCheckerActions.approveAction((String) field.get(null)));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        for (Field field : UpdateUserActions.class.getDeclaredFields()) {
            try {
                updateUserActions.add((String) field.get(null));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        List<ModulePermissionDTO> permissionsList = new ArrayList<>();

        for (String module : allModules) {
            List<String> permissions = new ArrayList<>(allActions);
            if (ApplicationModules.MAKER_CHECKER.equals(module)) {
                permissions = makerCheckerActions;
            } else if (ApplicationModules.USER.equals(module)) {
                permissions.addAll(updateUserActions);
            }
            permissionsList.add(new ModulePermissionDTO(module, allScopes, permissions));
        }

        return permissionsList;
    }
}
