package com.tezza.gatewayservice.saga.userservice.dto;

import java.util.List;

public class RoleModulePermissionDTO {
    private String role;

    private List<PermissionsLiteDTO> permissions;

    public RoleModulePermissionDTO() {
    }

    public RoleModulePermissionDTO(String role, List<PermissionsLiteDTO> permissions) {
        this.role = role;
        this.permissions = permissions;
    }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public List<PermissionsLiteDTO> getPermissions() { return permissions; }
    public void setPermissions(List<PermissionsLiteDTO> permissions) { this.permissions = permissions; }

    public static class PermissionsLiteDTO {
        private String module;
        private String actions;
        private String scope;

        public PermissionsLiteDTO() {
        }

        public PermissionsLiteDTO(String module, String actions, String scope) {
            this.module = module;
            this.actions = actions;
            this.scope = scope;
        }

        public String getModule() { return module; }
        public void setModule(String module) { this.module = module; }

        public String getActions() { return actions; }
        public void setActions(String actions) { this.actions = actions; }

        public String getScope() { return scope; }
        public void setScope(String scope) { this.scope = scope; }
    }
}
