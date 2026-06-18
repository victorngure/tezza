package com.tezza.gatewayservice.saga.userservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class AccessRuleCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter actions;
    private StringFilter module;
    private StringFilter scope;
    private LongFilter roleId;
    private Boolean distinct;

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getActions() {
        return actions;
    }

    public void setActions(StringFilter actions) {
        this.actions = actions;
    }

    public StringFilter getModule() {
        return module;
    }

    public void setModule(StringFilter module) {
        this.module = module;
    }

    public StringFilter getScope() {
        return scope;
    }

    public void setScope(StringFilter scope) {
        this.scope = scope;
    }

    public LongFilter getRoleId() {
        return roleId;
    }

    public void setRoleId(LongFilter roleId) {
        this.roleId = roleId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    public AccessRuleCriteria() {
    }

    public AccessRuleCriteria(AccessRuleCriteria other) {
        super(other);

        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.actions = other.actions == null ? null : other.actions.copy();
        this.module = other.module == null ? null : other.module.copy();
        this.scope = other.scope == null ? null : other.scope.copy();
        this.roleId = other.roleId == null ? null : other.roleId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public AccessRuleCriteria copy() {
        return new AccessRuleCriteria(this);
    }
}

