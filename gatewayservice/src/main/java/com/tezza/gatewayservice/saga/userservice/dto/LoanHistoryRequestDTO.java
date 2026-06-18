package com.tezza.gatewayservice.saga.userservice.dto;

import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.util.Date;

public class LoanHistoryRequestDTO extends GenericDTO {
    private Long id;
    private String nationalId;
    private String requestPayload;
    private String responsePayload;
    private String status;

    public LoanHistoryRequestDTO() {
    }

    public LoanHistoryRequestDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                 Long id, String nationalId, String requestPayload, String responsePayload, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.nationalId = nationalId;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    @Override
    public String toString() {
        return "LoanHistoryRequestDTO{" +
                "id=" + id +
                ", nationalId='" + nationalId + '\'' +
                ", requestPayload='" + requestPayload + '\'' +
                ", responsePayload='" + responsePayload + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}