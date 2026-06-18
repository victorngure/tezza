package com.tezza.userservice.criteria;

import com.tezza.userservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class PasswordResetRequestCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter userId;
    private StringFilter username;
    private StringFilter fullNames;
    private StringFilter userType;
    private StringFilter status;
    private BooleanFilter otpVerified;
    private BooleanFilter securityQuestionsVerified;
    private StringFilter remarks;
    private Boolean distinct;

    public PasswordResetRequestCriteria() {
    }

    public PasswordResetRequestCriteria(PasswordResetRequestCriteria other) {
        super(other);

        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.userId = other.userId == null ? null : other.userId.copy();
        this.username = other.username == null ? null : other.username.copy();
        this.fullNames = other.fullNames == null ? null : other.fullNames.copy();
        this.userType = other.userType == null ? null : other.userType.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.otpVerified = other.otpVerified == null ? null : other.otpVerified.copy();
        this.securityQuestionsVerified = other.securityQuestionsVerified == null ? null : other.securityQuestionsVerified.copy();
        this.remarks = other.remarks == null ? null : other.remarks.copy();
        this.distinct = other.distinct;
    }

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

    public StringFilter getUsername() {
        return username;
    }

    public void setUsername(StringFilter username) {
        this.username = username;
    }

    public StringFilter getFullNames() {
        return fullNames;
    }

    public void setFullNames(StringFilter fullNames) {
        this.fullNames = fullNames;
    }

    public StringFilter getUserType() {
        return userType;
    }

    public void setUserType(StringFilter userType) {
        this.userType = userType;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public BooleanFilter getOtpVerified() {
        return otpVerified;
    }

    public void setOtpVerified(BooleanFilter otpVerified) {
        this.otpVerified = otpVerified;
    }

    public BooleanFilter getSecurityQuestionsVerified() {
        return securityQuestionsVerified;
    }

    public void setSecurityQuestionsVerified(BooleanFilter securityQuestionsVerified) {
        this.securityQuestionsVerified = securityQuestionsVerified;
    }

    public StringFilter getRemarks() {
        return remarks;
    }

    public void setRemarks(StringFilter remarks) {
        this.remarks = remarks;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public PasswordResetRequestCriteria copy() {
        return new PasswordResetRequestCriteria(this);
    }
}
