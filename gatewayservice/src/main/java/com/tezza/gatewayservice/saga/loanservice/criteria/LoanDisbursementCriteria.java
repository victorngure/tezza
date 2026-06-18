package com.tezza.gatewayservice.saga.loanservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class LoanDisbursementCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter loanApplicationId;
    private LongFilter loanContractId;
    private StringFilter loanNumber;
    private StringFilter disbursementStatus;
    private BigDecimalFilter amountDisbursed;
    private StringFilter mpesaReferenceNumber;
    private StringFilter disbursementDate;
    private BigDecimalFilter processingFee;
    private BigDecimalFilter outstandingPrincipal;
    private BigDecimalFilter outstandingInterest;
    private BigDecimalFilter totalOutstandingBalance;
    private LongFilter installments;
    private BigDecimalFilter amountDues;
    private BigDecimalFilter amountPaid;
    private Boolean distinct;

    public LoanDisbursementCriteria() {}

    public LoanDisbursementCriteria(LoanDisbursementCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.loanApplicationId = other.loanApplicationId == null ? null : other.loanApplicationId.copy();
        this.loanContractId = other.loanContractId == null ? null : other.loanContractId.copy();
        this.loanNumber = other.loanNumber == null ? null : other.loanNumber.copy();
        this.disbursementStatus = other.disbursementStatus == null ? null : other.disbursementStatus.copy();
        this.amountDisbursed = other.amountDisbursed == null ? null : other.amountDisbursed.copy();
        this.mpesaReferenceNumber = other.mpesaReferenceNumber == null ? null : other.mpesaReferenceNumber.copy();
        this.disbursementDate = other.disbursementDate == null ? null : other.disbursementDate.copy();
        this.processingFee = other.processingFee == null ? null : other.processingFee.copy();
        this.outstandingPrincipal = other.outstandingPrincipal == null ? null : other.outstandingPrincipal.copy();
        this.outstandingInterest = other.outstandingInterest == null ? null : other.outstandingInterest.copy();
        this.totalOutstandingBalance = other.totalOutstandingBalance == null ? null : other.totalOutstandingBalance.copy();
        this.installments = other.installments == null ? null : other.installments.copy();
        this.amountDues = other.amountDues == null ? null : other.amountDues.copy();
        this.amountPaid = other.amountPaid == null ? null : other.amountPaid.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }
    public LongFilter getLoanApplicationId() { return loanApplicationId; }
    public void setLoanApplicationId(LongFilter loanApplicationId) { this.loanApplicationId = loanApplicationId; }
    public LongFilter getLoanContractId() { return loanContractId; }
    public void setLoanContractId(LongFilter loanContractId) { this.loanContractId = loanContractId; }
    public StringFilter getLoanNumber() { return loanNumber; }
    public void setLoanNumber(StringFilter loanNumber) { this.loanNumber = loanNumber; }
    public StringFilter getDisbursementStatus() { return disbursementStatus; }
    public void setDisbursementStatus(StringFilter disbursementStatus) { this.disbursementStatus = disbursementStatus; }
    public BigDecimalFilter getAmountDisbursed() { return amountDisbursed; }
    public void setAmountDisbursed(BigDecimalFilter amountDisbursed) { this.amountDisbursed = amountDisbursed; }
    public StringFilter getMpesaReferenceNumber() { return mpesaReferenceNumber; }
    public void setMpesaReferenceNumber(StringFilter mpesaReferenceNumber) { this.mpesaReferenceNumber = mpesaReferenceNumber; }
    public StringFilter getDisbursementDate() { return disbursementDate; }
    public void setDisbursementDate(StringFilter disbursementDate) { this.disbursementDate = disbursementDate; }
    public BigDecimalFilter getProcessingFee() { return processingFee; }
    public void setProcessingFee(BigDecimalFilter processingFee) { this.processingFee = processingFee; }
    public BigDecimalFilter getOutstandingPrincipal() { return outstandingPrincipal; }
    public void setOutstandingPrincipal(BigDecimalFilter outstandingPrincipal) { this.outstandingPrincipal = outstandingPrincipal; }
    public BigDecimalFilter getOutstandingInterest() { return outstandingInterest; }
    public void setOutstandingInterest(BigDecimalFilter outstandingInterest) { this.outstandingInterest = outstandingInterest; }
    public BigDecimalFilter getTotalOutstandingBalance() { return totalOutstandingBalance; }
    public void setTotalOutstandingBalance(BigDecimalFilter totalOutstandingBalance) { this.totalOutstandingBalance = totalOutstandingBalance; }
    public LongFilter getInstallments() { return installments; }
    public void setInstallments(LongFilter installments) { this.installments = installments; }
    public BigDecimalFilter getAmountDues() { return amountDues; }
    public void setAmountDues(BigDecimalFilter amountDues) { this.amountDues = amountDues; }
    public BigDecimalFilter getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimalFilter amountPaid) { this.amountPaid = amountPaid; }
    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    @Override
    public LoanDisbursementCriteria copy() {
        return new LoanDisbursementCriteria(this);
    }
}
