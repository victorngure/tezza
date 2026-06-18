package com.tezza.userservice.model.views;

import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;

@Entity
@Immutable
@Table(name = "customer_report_view")
public class CustomerReport {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "external_user_id")
    private String externalUserId;

    @Column(name = "full_names")
    private String fullNames;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "national_id")
    private String nationalId;

    @Column(name = "status")
    private String status;

    @Column(name = "created_at")
    private Date createdAt;

    @Column(name = "limit_amount")
    private BigDecimal limitAmount;

    @Column(name = "last_rescored_at")
    private Instant lastRescoredAt;

    @Column(name = "customer_type")
    private String customerType;

    protected CustomerReport() {}

    public Long getUserId() { return userId; }
    public String getExternalUserId() { return externalUserId; }
    public String getFullNames() { return fullNames; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getNationalId() { return nationalId; }
    public String getStatus() { return status; }
    public Date getCreatedAt() { return createdAt; }
    public BigDecimal getLimitAmount() { return limitAmount; }
    public Instant getLastRescoredAt() { return lastRescoredAt; }
    public String getCustomerType() { return customerType; }
}
