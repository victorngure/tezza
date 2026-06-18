package com.mwananchigo.loanservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "loan_applications")
public class LoanApplication extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "loan_application_seq")
    @SequenceGenerator(
            name = "loan_application_seq",
            sequenceName = "loan_application_sequence",
            allocationSize = 1
    )
    private Long id;

    private Long customerId;

    private String customerName;

    private String nationalId;

    private Long productId;

    private String productName;

    private String productCode;

    private BigDecimal amount;

    private BigDecimal disbursementAmount;

    private Integer loanTerm;

    private String repaymentFrequency;

    private String status;

    private String remarks;

    @Column(unique = true)
    private String loanApplicationReference;

    private Integer statusCheckAttempts = 0;

    private String phoneNumber;

    private String loanApplicationType;

    private String previousLoanApplicationReference;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate loanApplicationDate;

    private LocalDateTime disbursementClaimedAt;

    private String disbursementClaimId;

    public LoanApplication() {
        //
    }

    public LoanApplication(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                           Long id, Long customerId, String customerName, String nationalId,
                           Long productId, String productName, String productCode, BigDecimal amount,
                           Integer loanTerm, String repaymentFrequency, String status, String remarks,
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
        this.loanTerm = loanTerm;
        this.repaymentFrequency = repaymentFrequency;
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

    public Integer getLoanTerm() {
        return loanTerm;
    }

    public void setLoanTerm(Integer loanTerm) {
        this.loanTerm = loanTerm;
    }

    public String getRepaymentFrequency() {
        return repaymentFrequency;
    }

    public void setRepaymentFrequency(String repaymentFrequency) {
        this.repaymentFrequency = repaymentFrequency;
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
}
