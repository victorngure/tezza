package com.tezza.gatewayservice.saga.loanservice.dto;

import com.tezza.gatewayservice.shared.generic.GenericDTO;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class LoanRepaymentDTO extends GenericDTO implements Serializable {
    private Long id;

    private Long loanContractId;

    @NotNull
    private BigDecimal amount;

    @NotNull
    private String phoneNumber;

    @NotNull
    private String loanReference;

    private String repaymentReference;

    private String transactionId;

    private String status;

    private String statusDescription;

    public LoanRepaymentDTO() {}

    public LoanRepaymentDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                            Long id, Long loanContractId, BigDecimal amount,
                            String phoneNumber, String loanReference, String transactionId,
                            String status, String statusDescription, String repaymentReference) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanContractId = loanContractId;
        this.amount = amount;
        this.phoneNumber = phoneNumber;
        this.loanReference = loanReference;
        this.transactionId = transactionId;
        this.status = status;
        this.statusDescription = statusDescription;
        this.repaymentReference = repaymentReference;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getLoanContractId() { return loanContractId; }
    public void setLoanContractId(Long loanContractId) { this.loanContractId = loanContractId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getLoanReference() { return loanReference; }
    public void setLoanReference(String loanReference) { this.loanReference = loanReference; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getStatusDescription() { return statusDescription; }
    public void setStatusDescription(String statusDescription) { this.statusDescription = statusDescription; }
    public String getRepaymentReference() { return repaymentReference; }
    public void setRepaymentReference(String repaymentReference) { this.repaymentReference = repaymentReference; }

    @Override
    public String toString() {
        return "LoanRepaymentDTO{" +
                "id=" + id +
                ", loanContractId=" + loanContractId +
                ", amount=" + amount +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", loanReference='" + loanReference + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", status='" + status + '\'' +
                ", statusDescription='" + statusDescription + '\'' +
                ", repaymentReference='" + repaymentReference + '\'' +
                '}';
    }
}

