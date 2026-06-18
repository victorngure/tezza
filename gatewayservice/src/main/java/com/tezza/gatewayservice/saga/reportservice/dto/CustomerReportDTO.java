package com.tezza.gatewayservice.saga.reportservice.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;

public class CustomerReportDTO {
    private Long userId;
    private String externalUserId;
    private String fullNames;
    private String phoneNumber;
    private String nationalId;
    private String status;
    private Date createdAt;
    private BigDecimal limitAmount;
    private Instant lastRescoredAt;
    private String customerType;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getExternalUserId() {
        return externalUserId;
    }

    public void setExternalUserId(String externalUserId) {
        this.externalUserId = externalUserId;
    }

    public String getFullNames() {
        return fullNames;
    }

    public void setFullNames(String fullNames) {
        this.fullNames = fullNames;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public BigDecimal getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(BigDecimal limitAmount) {
        this.limitAmount = limitAmount;
    }

    public Instant getLastRescoredAt() {
        return lastRescoredAt;
    }

    public void setLastRescoredAt(Instant lastRescoredAt) {
        this.lastRescoredAt = lastRescoredAt;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }
}
