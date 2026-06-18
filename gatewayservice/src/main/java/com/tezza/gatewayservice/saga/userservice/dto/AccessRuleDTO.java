package com.tezza.gatewayservice.saga.userservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccessRuleDTO extends GenericDTO {
    private Long id;
    private String actions;
    private String module;
    private String scope;
    private RoleDTO role;

    public AccessRuleDTO() {
    }

    public AccessRuleDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                         Long id, String actions, String module, String scope, RoleDTO role) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.actions = actions;
        this.module = module;
        this.scope = scope;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getActions() {
        return actions;
    }

    public void setActions(String actions) {
        this.actions = actions;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public RoleDTO getRole() {
        return role;
    }

    public void setRole(RoleDTO role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "AccessRuleDTO{" +
                "id=" + id +
                ", actions='" + actions + '\'' +
                ", module='" + module + '\'' +
                ", scope='" + scope + '\'' +
                ", role=" + role +
                '}';
    }
}

