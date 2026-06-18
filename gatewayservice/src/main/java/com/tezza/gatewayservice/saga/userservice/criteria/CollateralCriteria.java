package com.tezza.gatewayservice.saga.userservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class CollateralCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter userId;
    private StringFilter collateralNumber;
    private StringFilter collateralType;
    private StringFilter status;
    private StringFilter location;
    private BooleanFilter isDefault;
    private Boolean distinct;

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public LongFilter getUserId() {
        return userId;
    }

    public void setUserId(LongFilter userId) {
        this.userId = userId;
    }

    public StringFilter getCollateralNumber() {
        return collateralNumber;
    }

    public void setCollateralNumber(StringFilter collateralNumber) {
        this.collateralNumber = collateralNumber;
    }

    public StringFilter getCollateralType() {
        return collateralType;
    }

    public void setCollateralType(StringFilter collateralType) {
        this.collateralType = collateralType;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public StringFilter getLocation() {
        return location;
    }

    public void setLocation(StringFilter location) {
        this.location = location;
    }

    public BooleanFilter getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(BooleanFilter isDefault) {
        this.isDefault = isDefault;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    public CollateralCriteria() {
    }

    public CollateralCriteria(CollateralCriteria other) {
        super(other);

        if (other == null) {
            return;
        }
        this.id = other.id == null ? null : other.id.copy();
        this.userId = other.userId == null ? null : other.userId.copy();
        this.collateralNumber = other.collateralNumber == null ? null : other.collateralNumber.copy();
        this.collateralType = other.collateralType == null ? null : other.collateralType.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.location = other.location == null ? null : other.location.copy();
        this.isDefault = other.isDefault == null ? null : other.isDefault.copy();
        this.distinct = other.distinct;
    }

    @Override
    public CollateralCriteria copy() {
        return new CollateralCriteria(this);
    }
}