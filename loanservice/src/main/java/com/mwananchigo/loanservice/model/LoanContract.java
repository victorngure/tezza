package com.mwananchigo.loanservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "loan_contracts")
public class LoanContract extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "loan_contract_seq")
    @SequenceGenerator(
            name = "loan_contract_seq",
            sequenceName = "loan_contract_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private LoanApplication loanApplication;

    private Long customerId;

    private String customerName;

    private String nationalId;

    private String phoneNumber;

    private Long productId;

    private String productName;

    private String productCode;

    private BigDecimal loanAmount;

    private BigDecimal disbursementAmount;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm")
    private Date disbursementDate;

    private String tenure;

    private String installmentFrequency;

    private String maturityDate;

    private String status;

    @Column(unique = true)
    private String loanReference;

    private BigDecimal principalAmount;

    private BigDecimal outstandingPrincipal;

    private BigDecimal outstandingInterest;

    private BigDecimal totalOutstandingBalance;

    private BigDecimal amountDue;

    private BigDecimal amountPaid;

    private Boolean canTopup = false;

    private BigDecimal eligibleTopupAmount;

    private BigDecimal maxLoanLimit;

    private LocalDate dueDate;

    private Integer daysInArrears;

    private BigDecimal penaltyAmount;

    public LoanContract() {
        // Default constructor for JPA
    }

    public LoanContract(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                        Long id, LoanApplication loanApplication, Long customerId,
                        String customerName, String nationalId, Long productId,
                        String productName, String productCode, BigDecimal disbursementAmount,
                        Date disbursementDate, String tenure, String installmentFrequency,
                        String maturityDate, String status, String loanReference,
                        BigDecimal principalAmount, BigDecimal outstandingPrincipal,
                        BigDecimal outstandingInterest, BigDecimal totalOutstandingBalance,
                        BigDecimal amountDue, BigDecimal amountPaid, Boolean canTopup,
                        BigDecimal eligibleTopupAmount, BigDecimal maxLoanLimit,
                        BigDecimal loanAmount, LocalDate dueDate, Integer daysInArrears,
                        BigDecimal penaltyAmount, String phoneNumber) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanApplication = loanApplication;
        this.customerId = customerId;
        this.customerName = customerName;
        this.nationalId = nationalId;
        this.productId = productId;
        this.productName = productName;
        this.productCode = productCode;
        this.disbursementAmount = disbursementAmount;
        this.disbursementDate = disbursementDate;
        this.tenure = tenure;
        this.installmentFrequency = installmentFrequency;
        this.maturityDate = maturityDate;
        this.status = status;
        this.loanReference = loanReference;
        this.principalAmount = principalAmount;
        this.outstandingPrincipal = outstandingPrincipal;
        this.outstandingInterest = outstandingInterest;
        this.totalOutstandingBalance = totalOutstandingBalance;
        this.amountDue = amountDue;
        this.amountPaid = amountPaid;
        this.canTopup = canTopup;
        this.eligibleTopupAmount = eligibleTopupAmount;
        this.maxLoanLimit = maxLoanLimit;
        this.loanAmount = loanAmount;
        this.dueDate = dueDate;
        this.daysInArrears = daysInArrears;
        this.penaltyAmount = penaltyAmount;
        this.phoneNumber = phoneNumber;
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

    public BigDecimal getDisbursementAmount() {
        return disbursementAmount;
    }
    public void setDisbursementAmount(BigDecimal disbursementAmount) {
        this.disbursementAmount = disbursementAmount;
    }

    public Date getDisbursementDate() {
        return disbursementDate;
    }
    public void setDisbursementDate(Date disbursementDate) {
        this.disbursementDate = disbursementDate;
    }

    public String getTenure() {
        return tenure;
    }
    public void setTenure(String tenure) {
        this.tenure = tenure;
    }

    public String getInstallmentFrequency() {
        return installmentFrequency;
    }
    public void setInstallmentFrequency(String installmentFrequency) { this.installmentFrequency = installmentFrequency; }

    public String getMaturityDate() {
        return maturityDate;
    }
    public void setMaturityDate(String maturityDate) {
        this.maturityDate = maturityDate;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getLoanReference() {
        return loanReference;
    }
    public void setLoanReference(String loanReference) {
        this.loanReference = loanReference;
    }

    public BigDecimal getPrincipalAmount() {
        return principalAmount;
    }
    public void setPrincipalAmount(BigDecimal principalAmount) {
        this.principalAmount = principalAmount;
    }

    public BigDecimal getOutstandingPrincipal() {
        return outstandingPrincipal;
    }
    public void setOutstandingPrincipal(BigDecimal outstandingPrincipal) { this.outstandingPrincipal = outstandingPrincipal; }

    public BigDecimal getOutstandingInterest() {
        return outstandingInterest;
    }
    public void setOutstandingInterest(BigDecimal outstandingInterest) { this.outstandingInterest = outstandingInterest; }

    public BigDecimal getTotalOutstandingBalance() {
        return totalOutstandingBalance;
    }
    public void setTotalOutstandingBalance(BigDecimal totalOutstandingBalance) { this.totalOutstandingBalance = totalOutstandingBalance; }

    public BigDecimal getAmountDue() {
        return amountDue;
    }
    public void setAmountDue(BigDecimal amountDue) {
        this.amountDue = amountDue;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }
    public void setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
    }

    public Boolean getCanTopup() {
        return canTopup;
    }
    public void setCanTopup(Boolean canTopup) {
        this.canTopup = canTopup;
    }

    public BigDecimal getEligibleTopupAmount() {
        return eligibleTopupAmount;
    }
    public void setEligibleTopupAmount(BigDecimal eligibleTopupAmount) { this.eligibleTopupAmount = eligibleTopupAmount; }

    public BigDecimal getMaxLoanLimit() {
        return maxLoanLimit;
    }
    public void setMaxLoanLimit(BigDecimal maxLoanLimit) {
        this.maxLoanLimit = maxLoanLimit;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }
    public void setLoanAmount(BigDecimal loanAmount) { this.loanAmount = loanAmount; }

    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Integer getDaysInArrears() {
        return daysInArrears;
    }
    public void setDaysInArrears(Integer daysInArrears) {
        this.daysInArrears = daysInArrears;
    }

    public BigDecimal getPenaltyAmount() {
        return penaltyAmount;
    }
    public void setPenaltyAmount(BigDecimal penaltyAmount) {
        this.penaltyAmount = penaltyAmount;
    }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
