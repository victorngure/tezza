package com.tezza.gatewayservice.saga.gatewayservice.dto;

import java.util.List;

public class ModulePermissionDTO {
    private String module;
    private List<String> scope;
    private List<String> permissions;

    public ModulePermissionDTO() {
    }

    public  ModulePermissionDTO(
            String module,
            List<String> scope,
            List<String> permissions) {
        this.module = module;
        this.scope = scope;
        this.permissions = permissions;
    }

    public String getModule() { return module; }
    public void setModule(String module) { this.module = module; }

    public List<String> getPermissions() { return permissions; }
    public void setPermissions(List<String> permissions) { this.permissions = permissions; }

    public List<String> getScope() { return scope; }
    public void setScope(List<String> scope) { this.scope = scope; }
}