package com.mwananchigo.loanservice.dto;

import com.mwananchigo.loanservice.shared.generic.GenericDTO;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class LoanApplicationDTO extends GenericDTO {
    private Long id;

    @NotNull
    private Long customerId;

    @NotEmpty
    private String customerName;

    @NotEmpty
    private String nationalId;

    @NotNull
    private Long productId;

    @NotEmpty
    private String productName;

    @NotEmpty
    private String productCode;

    @NotNull
    private BigDecimal amount;

    private BigDecimal disbursementAmount;

    private String repaymentFrequency;

    private Integer loanTerm;

    private String status;

    private String remarks;

    private String loanApplicationReference;

    private Integer statusCheckAttempts;

    private String phoneNumber;

    private String loanApplicationType;

    private String previousLoanApplicationReference;

    private LocalDate loanApplicationDate;

    private LocalDateTime disbursementClaimedAt;

    private String disbursementClaimId;

    public LoanApplicationDTO() {
        //
    }

    public LoanApplicationDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                              Long id, Long customerId, String customerName, String nationalId,
                              Long productId, String productName, String productCode, BigDecimal amount,
                              String repaymentFrequency, Integer loanTerm, String status, String remarks,
                              String loanApplicationReference, Integer statusCheckAttempts, String phoneNumber,
                              String loanApplicationType, String previousLoanApplicationReference,
                              LocalDate loanApplicationDate, BigDecimal disbursementAmount,
                              LocalDateTime disbursementClaimedAt, String disbursementClaimId) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.customerId = customerId;
        this.customerName = customerName;
        this.nationalId = nationalId;
        this.productId = productId;
        this.productName = productName;
        this.productCode = productCode;
        this.amount = amount;
        this.repaymentFrequency = repaymentFrequency;
        this.loanTerm = loanTerm;
        this.status = status;
        this.remarks = remarks;
        this.loanApplicationReference = loanApplicationReference;
        this.statusCheckAttempts = statusCheckAttempts;
        this.phoneNumber = phoneNumber;
        this.loanApplicationType = loanApplicationType;
        this.previousLoanApplicationReference = previousLoanApplicationReference;
        this.loanApplicationDate = loanApplicationDate;
        this.disbursementAmount = disbursementAmount;
        this.disbursementClaimedAt = disbursementClaimedAt;
        this.disbursementClaimId = disbursementClaimId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getRepaymentFrequency() {
        return repaymentFrequency;
    }

    public void setRepaymentFrequency(String repaymentFrequency) {
        this.repaymentFrequency = repaymentFrequency;
    }

    public Integer getLoanTerm() {
        return loanTerm;
    }

    public void setLoanTerm(Integer loanTerm) {
        this.loanTerm = loanTerm;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getLoanApplicationReference() {
        return loanApplicationReference;
    }

    public void setLoanApplicationReference(String loanApplicationReference) {
        this.loanApplicationReference = loanApplicationReference;
    }

    public Integer getStatusCheckAttempts() {
        return statusCheckAttempts;
    }

    public void setStatusCheckAttempts(Integer statusCheckAttempts) {
        this.statusCheckAttempts = statusCheckAttempts;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLoanApplicationType() {
        return loanApplicationType;
    }

    public void setLoanApplicationType(String loanApplicationType) {
        this.loanApplicationType = loanApplicationType;
    }

    public String getPreviousLoanApplicationReference() {
        return previousLoanApplicationReference;
    }

    public void setPreviousLoanApplicationReference(String previousLoanApplicationReference) {
        this.previousLoanApplicationReference = previousLoanApplicationReference;
    }

    public LocalDate getLoanApplicationDate() {
        return loanApplicationDate;
    }

    public void setLoanApplicationDate(LocalDate loanApplicationDate) {
        this.loanApplicationDate = loanApplicationDate;
    }

    public BigDecimal getDisbursementAmount() {
        return disbursementAmount;
    }

    public void setDisbursementAmount(BigDecimal disbursementAmount) {
        this.disbursementAmount = disbursementAmount;
    }

    public LocalDateTime getDisbursementClaimedAt() {
        return disbursementClaimedAt;
    }

    public void setDisbursementClaimedAt(LocalDateTime disbursementClaimedAt) {
        this.disbursementClaimedAt = disbursementClaimedAt;
    }

    public String getDisbursementClaimId() {
        return disbursementClaimId;
    }

    public void setDisbursementClaimId(String disbursementClaimId) {
        this.disbursementClaimId = disbursementClaimId;
    }

    @Override
    public String toString() {
        return "LoanApplicationDTO{" +
                "id=" + id +
                ", customerId=" + customerId +
                ", customerName='" + customerName + '\'' +
                ", nationalId='" + nationalId + '\'' +
                ", productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productCode='" + productCode + '\'' +
                ", amount=" + amount +
                ", repaymentFrequency='" + repaymentFrequency + '\'' +
                ", loanTerm=" + loanTerm +
                ", status='" + status + '\'' +
                ", remarks='" + remarks + '\'' +
                ", loanApplicationReference='" + loanApplicationReference + '\'' +
                ", statusCheckAttempts=" + statusCheckAttempts +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", loanApplicationType='" + loanApplicationType + '\'' +
                ", previousLoanApplicationReference='" + previousLoanApplicationReference + '\'' +
                ", loanApplicationDate=" + loanApplicationDate +
                ", disbursementAmount=" + disbursementAmount +
                ", disbursementClaimedAt=" + disbursementClaimedAt +
                ", disbursementClaimId='" + disbursementClaimId + '\'' +
                '}';
    }
}
