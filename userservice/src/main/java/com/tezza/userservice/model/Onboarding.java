package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "onboarding_requests")
public class Onboarding extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "onboarding_seq")
    @SequenceGenerator(
            name = "onboarding_seq",
            sequenceName = "onboarding_sequence",
            allocationSize = 1
    )
    private Long id;

    private String fullNames;

    private String phoneNumber;

    private String externalUserId;

    @Column(nullable = false)
    private String nationalId;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    private String externalStatus;

    private Integer validationCount;

    private String branch;

    public Onboarding() {
        // Default constructor for JPA
    }

    public Onboarding(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                      Long id, String fullNames, String phoneNumber, String externalUserId,
                      String nationalId, String requestPayload, String responsePayload,
                      String status, String externalStatus, Integer validationCount,
                      String branch) {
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
        this.branch = branch;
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
}
