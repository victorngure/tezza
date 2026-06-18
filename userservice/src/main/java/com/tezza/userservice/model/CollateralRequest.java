package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "collateral_requests")
public class CollateralRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "collateral_request_seq")
    @SequenceGenerator(
            name = "collateral_request_seq",
            sequenceName = "collateral_request_sequence",
            allocationSize = 1
    )
    private Long id;

    @Column(nullable = false)
    private String nationalId;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    public CollateralRequest() {
    }

    public CollateralRequest(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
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
}
