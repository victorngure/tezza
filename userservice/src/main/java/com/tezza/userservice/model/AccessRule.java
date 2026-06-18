package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

@Entity
@Table(name = "access_rules")
public class AccessRule extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "access_rule_seq")
    @SequenceGenerator(
            name = "access_rule_seq",
            sequenceName = "access_rule_sequence",
            allocationSize = 1
    )
    private Long id;

    private String actions;

    private String module;

    private String scope;

    @ManyToOne(fetch = FetchType.LAZY)
    private Role role;

    public AccessRule() {
        //
    }

    public AccessRule(Long id, String actions, String module, String scope, Role role) {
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
