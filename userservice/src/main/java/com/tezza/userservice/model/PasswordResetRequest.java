package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "password_reset_requests")
public class PasswordResetRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "password_reset_request_seq")
    @SequenceGenerator(
            name = "password_reset_request_seq",
            sequenceName = "password_reset_request_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String fullNames;

    @Column(nullable = false)
    private String userType;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private Boolean otpVerified;

    @Column(nullable = false)
    private Boolean securityQuestionsVerified;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    public PasswordResetRequest() {
        // Default constructor for JPA
    }

    public PasswordResetRequest(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                Long id, User user, String username, String fullNames, String userType, String status,
                                Boolean otpVerified, Boolean securityQuestionsVerified, String remarks) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.user = user;
        this.username = username;
        this.fullNames = fullNames;
        this.userType = userType;
        this.status = status;
        this.otpVerified = otpVerified;
        this.securityQuestionsVerified = securityQuestionsVerified;
        this.remarks = remarks;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullNames() {
        return fullNames;
    }

    public void setFullNames(String fullNames) {
        this.fullNames = fullNames;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getOtpVerified() {
        return otpVerified;
    }

    public void setOtpVerified(Boolean otpVerified) {
        this.otpVerified = otpVerified;
    }

    public Boolean getSecurityQuestionsVerified() {
        return securityQuestionsVerified;
    }

    public void setSecurityQuestionsVerified(Boolean securityQuestionsVerified) {
        this.securityQuestionsVerified = securityQuestionsVerified;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
