package com.tezza.gatewayservice.saga.userservice.dto;

import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.util.Date;

public class OnboardingDTO extends GenericDTO {
    private Long id;

    private String fullNames;

    private String phoneNumber;

    private String externalUserId;

    private String nationalId;

    private String requestPayload;

    private String responsePayload;

    private String status;

    private String externalStatus;

    private Integer validationCount;

    private String branch;

    public OnboardingDTO() {
        // Default constructor
    }

    public OnboardingDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                         Long id, String fullNames, String phoneNumber, String externalUserId,
                         String nationalId, String requestPayload, String responsePayload,
                         String status, String externalStatus, Integer validationCount) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.fullNames = fullNames;
        this.phoneNumber = phoneNumber;
        this.externalUserId = externalUserId;
        this.nationalId = nationalId;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.status = status;
        this.externalStatus = externalStatus;
        this.validationCount = validationCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getExternalUserId() {
        return externalUserId;
    }

    public void setExternalUserId(String externalUserId) {
        this.externalUserId = externalUserId;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getRequestPayload() {
        return requestPayload;
    }

    public void setRequestPayload(String requestPayload) {
        this.requestPayload = requestPayload;
    }

    public String getResponsePayload() {
        return responsePayload;
    }

    public void setResponsePayload(String responsePayload) {
        this.responsePayload = responsePayload;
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

    public Integer getValidationCount() {
        return validationCount;
    }

    public void setValidationCount(Integer validationCount) {
        this.validationCount = validationCount;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "OnboardingDTO{" +
                "id=" + id +
                ", fullNames='" + fullNames + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", externalUserId='" + externalUserId + '\'' +
                ", nationalId='" + nationalId + '\'' +
                ", requestPayload='" + requestPayload + '\'' +
                ", responsePayload='" + responsePayload + '\'' +
                ", status='" + status + '\'' +
                ", externalStatus='" + externalStatus + '\'' +
                ", validationCount=" + validationCount +
                ", branch='" + branch + '\'' +
                '}';
    }
}
