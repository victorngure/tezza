package com.mwananchigo.loanservice.model;

import com.mwananchigo.loanservice.shared.generic.GenericDTO;
import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "repayment_schedules")
public class RepaymentSchedule extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "repayment_schedule_seq")
    @SequenceGenerator(
            name = "repayment_schedule_seq",
            sequenceName = "repayment_schedule_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private LoanContract loanContract;

    private Integer installmentNumber;

    private Date dueDate;

    private BigDecimal principalAmount;

    private BigDecimal interestAmount;

    private BigDecimal otherCharges;

    private BigDecimal totalAmount;

    private BigDecimal amountPaid;

    private LocalDate datePaid;

    private String status;

    public RepaymentSchedule() {
    }

    public RepaymentSchedule(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                             Long id, LoanContract loanContract, Integer installmentNumber,
                             Date dueDate, BigDecimal principalAmount, BigDecimal interestAmount,
                             BigDecimal otherCharges, BigDecimal totalAmount, String status,
                             BigDecimal amountPaid, LocalDate datePaid) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanContract = loanContract;
        this.installmentNumber = installmentNumber;
        this.dueDate = dueDate;
        this.principalAmount = principalAmount;
        this.interestAmount = interestAmount;
        this.otherCharges = otherCharges;
        this.totalAmount = totalAmount;
        this.status = status;
        this.amountPaid = amountPaid;
        this.datePaid = datePaid;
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

    public Integer getInstallmentNumber() {
        return installmentNumber;
    }

    public void setInstallmentNumber(Integer installmentNumber) {
        this.installmentNumber = installmentNumber;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public BigDecimal getPrincipalAmount() {
        return principalAmount;
    }

    public void setPrincipalAmount(BigDecimal principalAmount) {
        this.principalAmount = principalAmount;
    }

    public BigDecimal getInterestAmount() {
        return interestAmount;
    }

    public void setInterestAmount(BigDecimal interestAmount) {
        this.interestAmount = interestAmount;
    }

    public BigDecimal getOtherCharges() {
        return otherCharges;
    }

    public void setOtherCharges(BigDecimal otherCharges) {
        this.otherCharges = otherCharges;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getAmountPaid() { return amountPaid; }

    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }

    public LocalDate getDatePaid() { return datePaid; }

    public void setDatePaid(LocalDate datePaid) { this.datePaid = datePaid; }
}
