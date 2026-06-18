package com.mwananchigo.communicationservice.shared.generic;

import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

public class GenericCriteria implements Serializable {
    private static final long serialVersionUID = 1L;

    private InstantFilter createdAt;
    private InstantFilter modifiedAt;
    private StringFilter createdBy;
    private StringFilter modifiedBy;

    public InstantFilter getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(InstantFilter createdAt) {
        this.createdAt = createdAt;
    }

    public InstantFilter getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(InstantFilter modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public StringFilter getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(StringFilter modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public GenericCriteria() {
    }

    public GenericCriteria(GenericCriteria other) {
        if(other == null) {
            return;
        }

        this.createdAt = other.createdAt == null ? null : other.createdAt.copy();
        this.modifiedAt = other.modifiedAt == null ? null : other.modifiedAt.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
        this.modifiedBy = other.modifiedBy == null ? null : other.modifiedBy.copy();
    }
}
