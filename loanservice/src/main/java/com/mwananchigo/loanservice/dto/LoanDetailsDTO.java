package com.mwananchigo.loanservice.dto;

import com.mwananchigo.loanservice.shared.generic.GenericDTO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class LoanDetailsDTO extends GenericDTO implements Serializable {
    private Long id;
    private Long loanApplicationId;
    private Long loanContractId;
    private String loanNumber;
    private String disbursementStatus;
    private BigDecimal amountDisbursed;
    private String mpesaReferenceNumber;
    private String disbursementDate;
    private BigDecimal processingFee;
    private BigDecimal outstandingPrincipal;
    private BigDecimal outstandingInterest;
    private BigDecimal totalOutstandingBalance;
    private Integer installments;
    private BigDecimal amountDues;
    private BigDecimal amountPaid;
    private BigDecimal penaltyAmount;

    public LoanDetailsDTO() {}

    public LoanDetailsDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                          Long id, Long loanApplicationId, Long loanContractId,
                          String loanNumber, String disbursementStatus, BigDecimal amountDisbursed,
                          String mpesaReferenceNumber, String disbursementDate, BigDecimal processingFee,
                          BigDecimal outstandingPrincipal, BigDecimal outstandingInterest, BigDecimal totalOutstandingBalance,
                          Integer installments, BigDecimal amountDues, BigDecimal amountPaid,
                          BigDecimal penaltyAmount) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanApplicationId = loanApplicationId;
        this.loanContractId = loanContractId;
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
        this.penaltyAmount = penaltyAmount;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getLoanApplicationId() { return loanApplicationId; }
    public void setLoanApplicationId(Long loanApplicationId) { this.loanApplicationId = loanApplicationId; }

    public Long getLoanContractId() { return loanContractId; }
    public void setLoanContractId(Long loanContractId) { this.loanContractId = loanContractId; }

    public String getLoanNumber() { return loanNumber; }
    public void setLoanNumber(String loanNumber) { this.loanNumber = loanNumber; }

    public String getDisbursementStatus() { return disbursementStatus; }
    public void setDisbursementStatus(String disbursementStatus) { this.disbursementStatus = disbursementStatus; }

    public BigDecimal getAmountDisbursed() { return amountDisbursed; }
    public void setAmountDisbursed(BigDecimal amountDisbursed) { this.amountDisbursed = amountDisbursed; }

    public String getMpesaReferenceNumber() { return mpesaReferenceNumber; }
    public void setMpesaReferenceNumber(String mpesaReferenceNumber) { this.mpesaReferenceNumber = mpesaReferenceNumber; }

    public String getDisbursementDate() { return disbursementDate; }
    public void setDisbursementDate(String disbursementDate) { this.disbursementDate = disbursementDate; }

    public BigDecimal getProcessingFee() { return processingFee; }
    public void setProcessingFee(BigDecimal processingFee) { this.processingFee = processingFee; }

    public BigDecimal getOutstandingPrincipal() { return outstandingPrincipal; }
    public void setOutstandingPrincipal(BigDecimal outstandingPrincipal) { this.outstandingPrincipal = outstandingPrincipal; }

    public BigDecimal getOutstandingInterest() { return outstandingInterest; }
    public void setOutstandingInterest(BigDecimal outstandingInterest) { this.outstandingInterest = outstandingInterest; }

    public BigDecimal getTotalOutstandingBalance() { return totalOutstandingBalance; }
    public void setTotalOutstandingBalance(BigDecimal totalOutstandingBalance) { this.totalOutstandingBalance = totalOutstandingBalance; }

    public Integer getInstallments() { return installments; }
    public void setInstallments(Integer installments) { this.installments = installments; }

    public BigDecimal getAmountDues() { return amountDues; }
    public void setAmountDues(BigDecimal amountDues) { this.amountDues = amountDues; }

    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }

    public BigDecimal getPenaltyAmount() { return penaltyAmount; }
    public void setPenaltyAmount(BigDecimal penaltyAmount) { this.penaltyAmount = penaltyAmount; }

    @Override
    public String toString() {
        return "LoanDisbursementDTO{" +
                "id=" + id +
                ", loanApplicationId=" + loanApplicationId +
                ", loanContractId=" + loanContractId +
                ", loanNumber='" + loanNumber + '\'' +
                ", disbursementStatus='" + disbursementStatus + '\'' +
                ", amountDisbursed=" + amountDisbursed +
                ", mpesaReferenceNumber='" + mpesaReferenceNumber + '\'' +
                ", disbursementDate='" + disbursementDate + '\'' +
                ", processingFee=" + processingFee +
                ", outstandingPrincipal=" + outstandingPrincipal +
                ", outstandingInterest=" + outstandingInterest +
                ", totalOutstandingBalance=" + totalOutstandingBalance +
                ", installments=" + installments +
                ", amountDues=" + amountDues +
                ", amountPaid=" + amountPaid +
                ", penaltyAmount=" + penaltyAmount +
                '}';
    }
}

