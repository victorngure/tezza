package com.tezza.gatewayservice.saga.loanservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class LoanRepaymentCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter loanContractId;
    private BigDecimalFilter amount;
    private StringFilter phoneNumber;
    private StringFilter loanReference;
    private StringFilter transactionId;
    private StringFilter status;
    private StringFilter statusDescription;
    private StringFilter repaymentReference;
    private Boolean distinct;

    public LoanRepaymentCriteria() {}

    public LoanRepaymentCriteria(LoanRepaymentCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.loanContractId = other.loanContractId == null ? null : other.loanContractId.copy();
        this.amount = other.amount == null ? null : other.amount.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.loanReference = other.loanReference == null ? null : other.loanReference.copy();
        this.transactionId = other.transactionId == null ? null : other.transactionId.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.statusDescription = other.statusDescription == null ? null : other.statusDescription.copy();
        this.repaymentReference = other.repaymentReference == null ? null : other.repaymentReference.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }
    public LongFilter getLoanContractId() { return loanContractId; }
    public void setLoanContractId(LongFilter loanContractId) { this.loanContractId = loanContractId; }
    public BigDecimalFilter getAmount() { return amount; }
    public void setAmount(BigDecimalFilter amount) { this.amount = amount; }
    public StringFilter getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(StringFilter phoneNumber) { this.phoneNumber = phoneNumber; }
    public StringFilter getLoanReference() { return loanReference; }
    public void setLoanReference(StringFilter loanReference) { this.loanReference = loanReference; }
    public StringFilter getTransactionId() { return transactionId; }
    public void setTransactionId(StringFilter transactionId) { this.transactionId = transactionId; }
    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }
    public StringFilter getStatusDescription() { return statusDescription; }
    public void setStatusDescription(StringFilter statusDescription) { this.statusDescription = statusDescription; }
    public StringFilter getRepaymentReference() { return repaymentReference; }
    public void setRepaymentReference(StringFilter repaymentReference) { this.repaymentReference = repaymentReference; }
    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    @Override
    public LoanRepaymentCriteria copy() {
        return new LoanRepaymentCriteria(this);
    }
}
