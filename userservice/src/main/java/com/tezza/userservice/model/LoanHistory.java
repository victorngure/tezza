package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "loan_history")
public class LoanHistory extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "loan_history_seq")
    @SequenceGenerator(
            name = "loan_history_seq",
            sequenceName = "loan_history_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    private Long totalLoans;

    private Long activeLoans;

    private BigDecimal currentLoanBalance;

    private BigDecimal totalLoanBalance;

    private Long currentDaysInArrears;

    private BigDecimal highestApprovedAmount;

    private String status;

    public LoanHistory() {
    }

    public LoanHistory(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                       Long id, User user, String status, Long totalLoans, Long activeLoans,
                       BigDecimal currentLoanBalance, BigDecimal totalLoanBalance, BigDecimal highestApprovedAmount, Long currentDaysInArrears) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.user = user;
        this.status = status;
        this.totalLoans = totalLoans;
        this.activeLoans = activeLoans;
        this.currentLoanBalance = currentLoanBalance;
        this.totalLoanBalance = totalLoanBalance;
        this.currentDaysInArrears = currentDaysInArrears;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getTotalLoans() {
        return totalLoans;
    }

    public void setTotalLoans(Long totalLoans) {
        this.totalLoans = totalLoans;
    }

    public Long getActiveLoans() {
        return activeLoans;
    }

    public void setActiveLoans(Long activeLoans) {
        this.activeLoans = activeLoans;
    }

    public BigDecimal getCurrentLoanBalance() {
        return currentLoanBalance;
    }

    public void setCurrentLoanBalance(BigDecimal currentLoanBalance) {
        this.currentLoanBalance = currentLoanBalance;
    }

    public BigDecimal getTotalLoanBalance() {
        return totalLoanBalance;
    }

    public void setTotalLoanBalance(BigDecimal totalLoanBalance) {
        this.totalLoanBalance = totalLoanBalance;
    }

    public Long getCurrentDaysInArrears() {
        return currentDaysInArrears;
    }

    public void setCurrentDaysInArrears(Long currentDaysInArrears) {
        this.currentDaysInArrears = currentDaysInArrears;
    }

    public BigDecimal getHighestApprovedAmount() {
        return highestApprovedAmount;
    }

    public void setHighestApprovedAmount(BigDecimal highestApprovedAmount) {
        this.highestApprovedAmount = highestApprovedAmount;
    }
}
