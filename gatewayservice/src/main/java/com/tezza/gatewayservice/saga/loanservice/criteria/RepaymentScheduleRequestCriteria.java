package com.tezza.gatewayservice.saga.loanservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class RepaymentScheduleRequestCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter loanApplicationReference;
    private LongFilter loanContractId;
    private StringFilter status;
    private Boolean distinct;

    public RepaymentScheduleRequestCriteria() {}

    public RepaymentScheduleRequestCriteria(RepaymentScheduleRequestCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.loanApplicationReference = other.loanApplicationReference == null ? null : other.loanApplicationReference.copy();
        this.loanContractId = other.loanContractId == null ? null : other.loanContractId.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }
    public StringFilter getLoanApplicationReference() { return loanApplicationReference; }
    public void setLoanApplicationReference(StringFilter loanApplicationReference) { this.loanApplicationReference = loanApplicationReference; }
    public LongFilter getLoanContractId() { return loanContractId; }
    public void setLoanContractId(LongFilter loanContractId) { this.loanContractId = loanContractId; }
    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }
    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    @Override
    public RepaymentScheduleRequestCriteria copy() {
        return new RepaymentScheduleRequestCriteria(this);
    }
}

