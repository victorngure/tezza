package com.tezza.gatewayservice.saga.loanservice.dto;

import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class RepaymentScheduleDTO extends GenericDTO {
    private Long id;
    private Long loanContractId;
    private Integer installmentNumber;
    private Date dueDate;
    private BigDecimal principalAmount;
    private BigDecimal interestAmount;
    private BigDecimal otherCharges;
    private BigDecimal totalAmount;
    private BigDecimal amountPaid;
    private LocalDate datePaid;
    private String status;

    public RepaymentScheduleDTO() {}

    public RepaymentScheduleDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                Long id, Long loanContractId, Integer installmentNumber,
                                Date dueDate, BigDecimal principalAmount, BigDecimal interestAmount,
                                BigDecimal otherCharges, BigDecimal totalAmount, BigDecimal amountPaid, LocalDate datePaid, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanContractId = loanContractId;
        this.installmentNumber = installmentNumber;
        this.dueDate = dueDate;
        this.principalAmount = principalAmount;
        this.interestAmount = interestAmount;
        this.otherCharges = otherCharges;
        this.totalAmount = totalAmount;
        this.amountPaid = amountPaid;
        this.datePaid = datePaid;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getLoanContractId() { return loanContractId; }
    public void setLoanContractId(Long loanContractId) { this.loanContractId = loanContractId; }

    public Integer getInstallmentNumber() { return installmentNumber; }
    public void setInstallmentNumber(Integer installmentNumber) { this.installmentNumber = installmentNumber; }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }

    public BigDecimal getPrincipalAmount() { return principalAmount; }
    public void setPrincipalAmount(BigDecimal principalAmount) { this.principalAmount = principalAmount; }

    public BigDecimal getInterestAmount() { return interestAmount; }
    public void setInterestAmount(BigDecimal interestAmount) { this.interestAmount = interestAmount; }

    public BigDecimal getOtherCharges() { return otherCharges; }
    public void setOtherCharges(BigDecimal otherCharges) { this.otherCharges = otherCharges; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }

    public LocalDate getDatePaid() { return datePaid; }
    public void setDatePaid(LocalDate datePaid) { this.datePaid = datePaid; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "RepaymentScheduleDTO{" +
                "id=" + id +
                ", loanContractId=" + loanContractId +
                ", installmentNumber=" + installmentNumber +
                ", dueDate=" + dueDate +
                ", principalAmount=" + principalAmount +
                ", interestAmount=" + interestAmount +
                ", otherCharges=" + otherCharges +
                ", totalAmount=" + totalAmount +
                ", amountPaid=" + amountPaid +
                ", datePaid=" + datePaid +
                ", status='" + status + '\'' +
                '}';
    }
}
