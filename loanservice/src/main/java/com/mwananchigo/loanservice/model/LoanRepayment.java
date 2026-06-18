package com.mwananchigo.loanservice.model;

import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "loan_repayment")
public class LoanRepayment extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "loan_repayment_seq")
    @SequenceGenerator(
            name = "loan_repayment_seq",
            sequenceName = "loan_repayment_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private LoanContract loanContract;

    private BigDecimal amount;

    private String phoneNumber;

    private String loanReference;

    private String transactionId;

    public String status;

    public String statusDescription;

    private String repaymentReference;

    public LoanRepayment() {
        //
    }

    public LoanRepayment(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                         Long id, LoanContract loanContract, BigDecimal amount,
                         String phoneNumber, String loanReference, String transactionId,
                         String status, String statusDescription, String repaymentReference) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanContract = loanContract;
        this.amount = amount;
        this.phoneNumber = phoneNumber;
        this.loanReference = loanReference;
        this.transactionId = transactionId;
        this.status = status;
        this.statusDescription = statusDescription;
        this.repaymentReference = repaymentReference;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LoanContract getLoanContract() {
        return loanContract;
    }

    public void setLoanContract(LoanContract loanContract) {
        this.loanContract = loanContract;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLoanReference() {
        return loanReference;
    }

    public void setLoanReference(String loanReference) {
        this.loanReference = loanReference;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusDescription() {
        return statusDescription;
    }

    public void setStatusDescription(String statusDescription) {
        this.statusDescription = statusDescription;
    }

    public String getRepaymentReference() {
        return repaymentReference;
    }

    public void setRepaymentReference(String repaymentReference) {
        this.repaymentReference = repaymentReference;
    }
}
