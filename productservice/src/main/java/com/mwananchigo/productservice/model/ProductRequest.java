package com.mwananchigo.productservice.model;

import com.mwananchigo.productservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

@Entity
@Table(name = "product_requests")
@Builder
public class ProductRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_request_seq")
    @SequenceGenerator(
            name = "product_request_seq",
            sequenceName = "product_request_sequence",
            allocationSize = 1
    )
    private Long id;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    public ProductRequest() {
    }

    public ProductRequest(Long id, String requestPayload, String responsePayload, String status) {
        this.id = id;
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
