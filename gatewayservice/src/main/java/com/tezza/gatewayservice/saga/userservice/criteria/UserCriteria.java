package com.tezza.gatewayservice.saga.userservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class UserCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter userId;
    private StringFilter externalUserId;
    private StringFilter fullNames;
    private StringFilter username;
    private StringFilter email;
    private StringFilter phoneNumber;
    private StringFilter status;
    private StringFilter externalStatus;
    private StringFilter nationalId;
    private StringFilter userType;
    private StringFilter branch;
    private IntegerFilter tokenVersion;
    private BooleanFilter canApplyLoan;
    private IntegerFilter securityQuestionAttempts;
    private BooleanFilter totpEnabled;
    private InstantFilter totpEnabledAt;
    private IntegerFilter totpFailedAttempts;
    private InstantFilter totpLockedUntil;
    private LongFilter roleId;
    private Boolean distinct;

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getUserId() {
        return userId;
    }

    public void setUserId(StringFilter userId) {
        this.userId = userId;
    }

    public StringFilter getExternalUserId() {
        return externalUserId;
    }

    public void setExternalUserId(StringFilter externalUserId) {
        this.externalUserId = externalUserId;
    }

    public StringFilter getFullNames() {
        return fullNames;
    }

    public void setFullNames(StringFilter fullNames) {
        this.fullNames = fullNames;
    }

    public StringFilter getUsername() {
        return username;
    }

    public void setUsername(StringFilter username) {
        this.username = username;
    }

    public StringFilter getEmail() {
        return email;
    }

    public void setEmail(StringFilter email) {
        this.email = email;
    }

    public StringFilter getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(StringFilter phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public StringFilter getExternalStatus() {
        return externalStatus;
    }

    public void setExternalStatus(StringFilter externalStatus) {
        this.externalStatus = externalStatus;
    }

    public StringFilter getNationalId() {
        return nationalId;
    }

    public void setNationalId(StringFilter nationalId) {
        this.nationalId = nationalId;
    }

    public StringFilter getUserType() {
        return userType;
    }

    public void setUserType(StringFilter userType) {
        this.userType = userType;
    }

    public StringFilter getBranch() {
        return branch;
    }

    public void setBranch(StringFilter branch) {
        this.branch = branch;
    }

    public IntegerFilter getTokenVersion() {
        return tokenVersion;
    }

    public void setTokenVersion(IntegerFilter tokenVersion) {
        this.tokenVersion = tokenVersion;
    }

    public BooleanFilter getCanApplyLoan() {
        return canApplyLoan;
    }

    public void setCanApplyLoan(BooleanFilter canApplyLoan) {
        this.canApplyLoan = canApplyLoan;
    }

    public IntegerFilter getSecurityQuestionAttempts() {
        return securityQuestionAttempts;
    }

    public void setSecurityQuestionAttempts(IntegerFilter securityQuestionAttempts) {
        this.securityQuestionAttempts = securityQuestionAttempts;
    }

    public BooleanFilter getTotpEnabled() {
        return totpEnabled;
    }

    public void setTotpEnabled(BooleanFilter totpEnabled) {
        this.totpEnabled = totpEnabled;
    }

    public InstantFilter getTotpEnabledAt() {
        return totpEnabledAt;
    }

    public void setTotpEnabledAt(InstantFilter totpEnabledAt) {
        this.totpEnabledAt = totpEnabledAt;
    }

    public IntegerFilter getTotpFailedAttempts() {
        return totpFailedAttempts;
    }

    public void setTotpFailedAttempts(IntegerFilter totpFailedAttempts) {
        this.totpFailedAttempts = totpFailedAttempts;
    }

    public InstantFilter getTotpLockedUntil() {
        return totpLockedUntil;
    }

    public void setTotpLockedUntil(InstantFilter totpLockedUntil) {
        this.totpLockedUntil = totpLockedUntil;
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

    public UserCriteria() {
        super();
    }

    public UserCriteria(UserCriteria other) {
        super(other);

        if(other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.userId = other.userId == null ? null : other.userId.copy();
        this.externalUserId = other.externalUserId == null ? null : other.externalUserId.copy();
        this.fullNames = other.fullNames == null ? null : other.fullNames.copy();
        this.username = other.username == null ? null : other.username.copy();
        this.email = other.email == null ? null : other.email.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.externalStatus = other.externalStatus == null ? null : other.externalStatus.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.userType = other.userType == null ? null : other.userType.copy();
        this.branch = other.branch == null ? null : other.branch.copy();
        this.tokenVersion = other.tokenVersion == null ? null : other.tokenVersion.copy();
        this.canApplyLoan = other.canApplyLoan == null ? null : other.canApplyLoan.copy();
        this.securityQuestionAttempts = other.securityQuestionAttempts == null ? null : other.securityQuestionAttempts.copy();
        this.totpEnabled = other.totpEnabled == null ? null : other.totpEnabled.copy();
        this.totpEnabledAt = other.totpEnabledAt == null ? null : other.totpEnabledAt.copy();
        this.totpFailedAttempts = other.totpFailedAttempts == null ? null : other.totpFailedAttempts.copy();
        this.totpLockedUntil = other.totpLockedUntil == null ? null : other.totpLockedUntil.copy();
        this.roleId = other.roleId == null ? null : other.roleId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public UserCriteria copy() {
        return new UserCriteria(this);
    }
}
