package com.tezza.gatewayservice.saga.userservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthResponseDTO {

    private Long id;
    private String status;
    private String token;
    private String username;
    private String phoneNumber;
    private String fullNames;
    private String userId;
    private Date lastLoginDate;
    private String userType;
    private Boolean resetPassword;
    private Boolean setSecurityQuestions;
    private Boolean totpEnabled;
    private Boolean totpRequired;

    public AuthResponseDTO() {
        // Default constructor
    }

    public AuthResponseDTO(Long id, String status, String token, String username, String fullNames, String userId,
                           Date lastLoginDate, String userType, String phoneNumber, Boolean resetPassword,
                           Boolean setSecurityQuestions) {
        this.id = id;
        this.status = status;
        this.token = token;
        this.username = username;
        this.fullNames = fullNames;
        this.userId = userId;
        this.lastLoginDate = lastLoginDate;
        this.userType = userType;
        this.phoneNumber = phoneNumber;
        this.resetPassword = resetPassword;
        this.setSecurityQuestions = setSecurityQuestions;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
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

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Date getLastLoginDate() {
        return lastLoginDate;
    }

    public void setLastLoginDate(Date lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Boolean getResetPassword() {
        return resetPassword;
    }

    public void setResetPassword(Boolean resetPassword) {
        this.resetPassword = resetPassword;
    }

    public Boolean getSetSecurityQuestions() {
        return setSecurityQuestions;
    }

    public void setSetSecurityQuestions(Boolean setSecurityQuestions) {
        this.setSecurityQuestions = setSecurityQuestions;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getTotpRequired() {
        return totpRequired;
    }

    public void setTotpRequired(Boolean totpRequired) {
        this.totpRequired = totpRequired;
    }

    public Boolean getTotpEnabled() {
        return totpEnabled;
    }

    public void setTotpEnabled(Boolean totpEnabled) {
        this.totpEnabled = totpEnabled;
    }
}
