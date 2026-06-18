package com.tezza.gatewayservice.saga.gatewayservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class MakerCheckerApprovalCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter makerCheckerRequestId;
    private IntegerFilter level;
    private StringFilter role;
    private LongFilter approverId;
    private StringFilter approverName;
    private StringFilter approverUsername;
    private StringFilter status;
    private StringFilter remarks;
    private Boolean distinct;

    public MakerCheckerApprovalCriteria() {
        //
    }

    public MakerCheckerApprovalCriteria(MakerCheckerApprovalCriteria other) {
        super(other);
        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.makerCheckerRequestId = other.makerCheckerRequestId == null ? null : other.makerCheckerRequestId.copy();
        this.level = other.level == null ? null : other.level.copy();
        this.role = other.role == null ? null : other.role.copy();
        this.approverId = other.approverId == null ? null : other.approverId.copy();
        this.approverName = other.approverName == null ? null : other.approverName.copy();
        this.approverUsername = other.approverUsername == null ? null : other.approverUsername.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.remarks = other.remarks == null ? null : other.remarks.copy();
        this.distinct = other.distinct;
    }

    @Override
    public MakerCheckerApprovalCriteria copy() {
        return new MakerCheckerApprovalCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public LongFilter getMakerCheckerRequestId() {
        return makerCheckerRequestId;
    }

    public void setMakerCheckerRequestId(LongFilter makerCheckerRequestId) {
        this.makerCheckerRequestId = makerCheckerRequestId;
    }

    public IntegerFilter getLevel() {
        return level;
    }

    public void setLevel(IntegerFilter level) {
        this.level = level;
    }

    public StringFilter getRole() {
        return role;
    }

    public void setRole(StringFilter role) {
        this.role = role;
    }

    public LongFilter getApproverId() {
        return approverId;
    }

    public void setApproverId(LongFilter approverId) {
        this.approverId = approverId;
    }

    public StringFilter getApproverName() {
        return approverName;
    }

    public void setApproverName(StringFilter approverName) {
        this.approverName = approverName;
    }

    public StringFilter getApproverUsername() {
        return approverUsername;
    }

    public void setApproverUsername(StringFilter approverUsername) {
        this.approverUsername = approverUsername;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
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
}
