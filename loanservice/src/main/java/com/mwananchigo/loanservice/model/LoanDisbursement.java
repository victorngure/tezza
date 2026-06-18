package com.mwananchigo.loanservice.model;

import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "loan_disbursements")
public class LoanDisbursement extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_application_id", nullable = false)
    private LoanApplication loanApplication;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_contract_id")
    private LoanContract loanContract;

    @Column(name = "loan_number")
    private String loanNumber;

    @Column(name = "disbursement_status", nullable = false)
    private String disbursementStatus;

    @Column(name = "amount_disbursed", precision = 19, scale = 2)
    private BigDecimal amountDisbursed;

    @Column(name = "mpesa_reference_number")
    private String mpesaReferenceNumber;

    @Column(name = "disbursement_date")
    private String disbursementDate;

    @Column(name = "processing_fee", precision = 19, scale = 2)
    private BigDecimal processingFee;

    @Column(name = "outstanding_principal", precision = 19, scale = 2)
    private BigDecimal outstandingPrincipal;

    @Column(name = "outstanding_interest", precision = 19, scale = 2)
    private BigDecimal outstandingInterest;

    @Column(name = "total_outstanding_balance", precision = 19, scale = 2)
    private BigDecimal totalOutstandingBalance;

    @Column(name = "installments")
    private Integer installments;

    @Column(name = "amount_dues", precision = 19, scale = 2)
    private BigDecimal amountDues;

    @Column(name = "amount_paid", precision = 19, scale = 2)
    private BigDecimal amountPaid;

    public LoanDisbursement() {
    }

    public LoanDisbursement(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                            Long id, LoanApplication loanApplication, LoanContract loanContract,
                            String loanNumber, String disbursementStatus, BigDecimal amountDisbursed,
                            String mpesaReferenceNumber, String disbursementDate, BigDecimal processingFee,
                            BigDecimal outstandingPrincipal, BigDecimal outstandingInterest, BigDecimal totalOutstandingBalance,
                            Integer installments, BigDecimal amountDues, BigDecimal amountPaid) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanApplication = loanApplication;
        this.loanContract = loanContract;
        this.loanNumber = loanNumber;
        this.disbursementStatus = disbursementStatus;
        this.amountDisbursed = amountDisbursed;
        this.mpesaReferenceNumber = mpesaReferenceNumber;
        this.disbursementDate = disbursementDate;
        this.processingFee = processingFee;
        this.outstandingPrincipal = outstandingPrincipal;
        this.outstandingInterest = outstandingInterest;
        this.totalOutstandingBalance = totalOutstandingBalance;
        this.installments = installments;
        this.amountDues = amountDues;
        this.amountPaid = amountPaid;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LoanApplication getLoanApplication() {
        return loanApplication;
    }

    public void setLoanApplication(LoanApplication loanApplication) {
        this.loanApplication = loanApplication;
    }

    public LoanContract getLoanContract() {
        return loanContract;
    }

    public void setLoanContract(LoanContract loanContract) {
        this.loanContract = loanContract;
    }

    public String getLoanNumber() {
        return loanNumber;
    }

    public void setLoanNumber(String loanNumber) {
        this.loanNumber = loanNumber;
    }

    public String getDisbursementStatus() {
        return disbursementStatus;
    }

    public void setDisbursementStatus(String disbursementStatus) {
        this.disbursementStatus = disbursementStatus;
    }

    public BigDecimal getAmountDisbursed() {
        return amountDisbursed;
    }

    public void setAmountDisbursed(BigDecimal amountDisbursed) {
        this.amountDisbursed = amountDisbursed;
    }

    public String getMpesaReferenceNumber() {
        return mpesaReferenceNumber;
    }

    public void setMpesaReferenceNumber(String mpesaReferenceNumber) {
        this.mpesaReferenceNumber = mpesaReferenceNumber;
    }

    public String getDisbursementDate() {
        return disbursementDate;
    }

    public void setDisbursementDate(String disbursementDate) {
        this.disbursementDate = disbursementDate;
    }

    public BigDecimal getProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(BigDecimal processingFee) {
        this.processingFee = processingFee;
    }

    public BigDecimal getOutstandingPrincipal() {
        return outstandingPrincipal;
    }

    public void setOutstandingPrincipal(BigDecimal outstandingPrincipal) {
        this.outstandingPrincipal = outstandingPrincipal;
    }

    public BigDecimal getOutstandingInterest() {
        return outstandingInterest;
    }

    public void setOutstandingInterest(BigDecimal outstandingInterest) {
        this.outstandingInterest = outstandingInterest;
    }

    public BigDecimal getTotalOutstandingBalance() {
        return totalOutstandingBalance;
    }

    public void setTotalOutstandingBalance(BigDecimal totalOutstandingBalance) {
        this.totalOutstandingBalance = totalOutstandingBalance;
    }

    public Integer getInstallments() {
        return installments;
    }

    public void setInstallments(Integer installments) {
        this.installments = installments;
    }

    public BigDecimal getAmountDues() {
        return amountDues;
    }

    public void setAmountDues(BigDecimal amountDues) {
        this.amountDues = amountDues;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
    }
}
