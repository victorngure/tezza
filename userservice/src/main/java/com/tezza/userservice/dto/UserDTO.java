package com.tezza.userservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.tezza.userservice.shared.generic.GenericDTO;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDTO extends GenericDTO {
    private Long id;
    private String userId;
    private String externalUserId;
    private String fullNames;
    private String username;
    private String email;
    private String phoneNumber;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    private String status;
    private String externalStatus;

    @NotNull
    private String nationalId;
    private String userType;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String fcmToken;
    private RoleDTO role;
    private LocalDateTime lastLoginDate;

    private Boolean resetPassword;
    private Integer passwordAttempts;
    private Boolean canApplyLoan;
    private String branch;
    private Integer tokenVersion;
    private Integer securityQuestionAttempts;
    private Boolean totpEnabled;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String totpSecret;

    private LocalDateTime totpEnabledAt;
    private Integer totpFailedAttempts;
    private LocalDateTime totpLockedUntil;

    public UserDTO() {
    }

    public UserDTO(Long id, String userId, String externalUserId, String fullNames, String username, String email,
                   String phoneNumber, String password, String status, String externalStatus, String nationalId,
                   String userType, String fcmToken, RoleDTO role, LocalDateTime lastLoginDate, Boolean resetPassword,
                   Integer passwordAttempts, Boolean canApplyLoan, String branch, Integer tokenVersion,
                   Integer securityQuestionAttempts, Boolean totpEnabled, String totpSecret,
                   LocalDateTime totpEnabledAt, Integer totpFailedAttempts, LocalDateTime totpLockedUntil) {
        this.id = id;
        this.userId = userId;
        this.externalUserId = externalUserId;
        this.fullNames = fullNames;
        this.username = username;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.status = status;
        this.externalStatus = externalStatus;
        this.nationalId = nationalId;
        this.userType = userType;
        this.fcmToken = fcmToken;
        this.role = role;
        this.lastLoginDate = lastLoginDate;
        this.resetPassword = resetPassword;
        this.passwordAttempts = passwordAttempts;
        this.canApplyLoan = canApplyLoan;
        this.branch = branch;
        this.tokenVersion = tokenVersion;
        this.securityQuestionAttempts = securityQuestionAttempts;
        this.totpEnabled = totpEnabled;
        this.totpSecret = totpSecret;
        this.totpEnabledAt = totpEnabledAt;
        this.totpFailedAttempts = totpFailedAttempts;
        this.totpLockedUntil = totpLockedUntil;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getExternalStatus() {
        return externalStatus;
    }

    public void setExternalStatus(String externalStatus) {
        this.externalStatus = externalStatus;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    public RoleDTO getRole() {
        return role;
    }

    public void setRole(RoleDTO role) {
        this.role = role;
    }

    public LocalDateTime getLastLoginDate() {
        return lastLoginDate;
    }

    public void setLastLoginDate(LocalDateTime lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    public Boolean getResetPassword() {
        return resetPassword;
    }

    public void setResetPassword(Boolean resetPassword) {
        this.resetPassword = resetPassword;
    }

    public Integer getPasswordAttempts() {
        return passwordAttempts;
    }

    public void setPasswordAttempts(Integer passwordAttempts) {
        this.passwordAttempts = passwordAttempts;
    }

    public Boolean getCanApplyLoan() {
        return canApplyLoan;
    }

    public void setCanApplyLoan(Boolean canApplyLoan) {
        this.canApplyLoan = canApplyLoan;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public Integer getTokenVersion() {
        return tokenVersion;
    }

    public void setTokenVersion(Integer tokenVersion) {
        this.tokenVersion = tokenVersion;
    }

    public Integer getSecurityQuestionAttempts() {
        return securityQuestionAttempts;
    }

    public void setSecurityQuestionAttempts(Integer securityQuestionAttempts) {
        this.securityQuestionAttempts = securityQuestionAttempts;
    }

    public Boolean getTotpEnabled() {
        return totpEnabled;
    }

    public void setTotpEnabled(Boolean totpEnabled) {
        this.totpEnabled = totpEnabled;
    }

    public String getTotpSecret() {
        return totpSecret;
    }

    public void setTotpSecret(String totpSecret) {
        this.totpSecret = totpSecret;
    }

    public LocalDateTime getTotpEnabledAt() {
        return totpEnabledAt;
    }

    public void setTotpEnabledAt(LocalDateTime totpEnabledAt) {
        this.totpEnabledAt = totpEnabledAt;
    }

    public Integer getTotpFailedAttempts() {
        return totpFailedAttempts;
    }

    public void setTotpFailedAttempts(Integer totpFailedAttempts) {
        this.totpFailedAttempts = totpFailedAttempts;
    }

    public LocalDateTime getTotpLockedUntil() {
        return totpLockedUntil;
    }

    public void setTotpLockedUntil(LocalDateTime totpLockedUntil) {
        this.totpLockedUntil = totpLockedUntil;
    }
}
