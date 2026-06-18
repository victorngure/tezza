package com.tezza.gatewayservice.saga.gatewayservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class MakerCheckerConfigCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter operationKey;
    private IntegerFilter totalLevels;
    private StringFilter status;
    private BooleanFilter allowSameUser;
    private BooleanFilter allowMultiplePendingRequestsPerCreator;
    private Boolean distinct;

    public MakerCheckerConfigCriteria() {
        //
    }

    public MakerCheckerConfigCriteria(MakerCheckerConfigCriteria other) {
        super(other);
        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.operationKey = other.operationKey == null ? null : other.operationKey.copy();
        this.totalLevels = other.totalLevels == null ? null : other.totalLevels.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.allowSameUser = other.allowSameUser == null ? null : other.allowSameUser.copy();
        this.allowMultiplePendingRequestsPerCreator = other.allowMultiplePendingRequestsPerCreator == null
                ? null
                : other.allowMultiplePendingRequestsPerCreator.copy();
        this.distinct = other.distinct;
    }

    @Override
    public MakerCheckerConfigCriteria copy() {
        return new MakerCheckerConfigCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getOperationKey() {
        return operationKey;
    }

    public void setOperationKey(StringFilter operationKey) {
        this.operationKey = operationKey;
    }

    public IntegerFilter getTotalLevels() {
        return totalLevels;
    }

    public void setTotalLevels(IntegerFilter totalLevels) {
        this.totalLevels = totalLevels;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public BooleanFilter getAllowSameUser() {
        return allowSameUser;
    }

    public void setAllowSameUser(BooleanFilter allowSameUser) {
        this.allowSameUser = allowSameUser;
    }

    public BooleanFilter getAllowMultiplePendingRequestsPerCreator() {
        return allowMultiplePendingRequestsPerCreator;
    }

    public void setAllowMultiplePendingRequestsPerCreator(BooleanFilter allowMultiplePendingRequestsPerCreator) {
        this.allowMultiplePendingRequestsPerCreator = allowMultiplePendingRequestsPerCreator;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
