package com.tezza.gatewayservice.saga.gatewayservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class AppVersionPolicyCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter platform;
    private IntegerFilter minimumSupportedBuildNumber;
    private IntegerFilter latestBuildNumber;
    private StringFilter updateUrl;
    private StringFilter remarks;
    private StringFilter status;
    private Boolean distinct;

    public AppVersionPolicyCriteria() {
        //
    }

    public AppVersionPolicyCriteria(AppVersionPolicyCriteria other) {
        super(other);
        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.platform = other.platform == null ? null : other.platform.copy();
        this.minimumSupportedBuildNumber = other.minimumSupportedBuildNumber == null
                ? null : other.minimumSupportedBuildNumber.copy();
        this.latestBuildNumber = other.latestBuildNumber == null ? null : other.latestBuildNumber.copy();
        this.updateUrl = other.updateUrl == null ? null : other.updateUrl.copy();
        this.remarks = other.remarks == null ? null : other.remarks.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    @Override
    public AppVersionPolicyCriteria copy() {
        return new AppVersionPolicyCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getPlatform() {
        return platform;
    }

    public void setPlatform(StringFilter platform) {
        this.platform = platform;
    }

    public IntegerFilter getMinimumSupportedBuildNumber() {
        return minimumSupportedBuildNumber;
    }

    public void setMinimumSupportedBuildNumber(IntegerFilter minimumSupportedBuildNumber) {
        this.minimumSupportedBuildNumber = minimumSupportedBuildNumber;
    }

    public IntegerFilter getLatestBuildNumber() {
        return latestBuildNumber;
    }

    public void setLatestBuildNumber(IntegerFilter latestBuildNumber) {
        this.latestBuildNumber = latestBuildNumber;
    }

    public StringFilter getUpdateUrl() {
        return updateUrl;
    }

    public void setUpdateUrl(StringFilter updateUrl) {
        this.updateUrl = updateUrl;
    }

    public StringFilter getRemarks() {
        return remarks;
    }

    public void setRemarks(StringFilter remarks) {
        this.remarks = remarks;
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
}
