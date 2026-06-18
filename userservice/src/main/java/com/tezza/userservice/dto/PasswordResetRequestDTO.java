package com.tezza.userservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.userservice.shared.generic.GenericDTO;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PasswordResetRequestDTO extends GenericDTO {
    private Long id;
    private UserDTO user;
    private String username;
    private String fullNames;
    private String userType;
    private String status;
    private Boolean otpVerified;
    private Boolean securityQuestionsVerified;
    private String remarks;

    public PasswordResetRequestDTO() {
    }

    public PasswordResetRequestDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                   Long id, UserDTO user, String username, String fullNames, String userType, String status,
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

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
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
