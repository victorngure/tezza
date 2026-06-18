package com.tezza.gatewayservice.saga.userservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class LoanHistoryRequestCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter nationalId;
    private StringFilter status;
    private Boolean distinct;

    public LoanHistoryRequestCriteria(LoanHistoryRequestCriteria other) {
        super(other);

        if (other == null) {
            return;
        }
        this.id = other.id == null ? null : other.id.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getNationalId() {
        return nationalId;
    }

    public void setNationalId(StringFilter nationalId) {
        this.nationalId = nationalId;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public LoanHistoryRequestCriteria copy() {
        return new LoanHistoryRequestCriteria(this);
    }
}