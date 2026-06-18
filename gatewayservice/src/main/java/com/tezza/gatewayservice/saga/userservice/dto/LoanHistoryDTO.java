package com.tezza.gatewayservice.saga.userservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.math.BigDecimal;
import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoanHistoryDTO extends GenericDTO {
    private Long id;
    private UserDTO user;
    private String status;
    private Long totalLoans;
    private Long activeLoans;
    private BigDecimal currentLoanBalance;
    private BigDecimal totalLoanBalance;
    private BigDecimal highestApprovedAmount;
    private Long currentDaysInArrears;

    public LoanHistoryDTO() {
    }

    public LoanHistoryDTO (Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                       Long id, UserDTO user, String status, Long totalLoans, Long activeLoans,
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

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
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

    @Override
    public String toString() {
        return "LoanHistoryDTO{" +
                "id=" + id +
                ", user=" + user +
                ", status='" + status + '\'' +
                ", totalLoans=" + totalLoans +
                ", activeLoans=" + activeLoans +
                ", currentLoanBalance=" + currentLoanBalance +
                ", totalLoanBalance=" + totalLoanBalance +
                ", highestApprovedAmount=" + highestApprovedAmount +
                ", currentDaysInArrears=" + currentDaysInArrears +
                '}';
    }
}