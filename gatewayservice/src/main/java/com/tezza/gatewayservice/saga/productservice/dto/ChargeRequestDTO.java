package com.tezza.gatewayservice.saga.productservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChargeRequestDTO implements Serializable {
    private Long id;
    private String productCode;
    private String requestPayload;
    private String responsePayload;
    private String status;

    public ChargeRequestDTO() {
    }

    public ChargeRequestDTO(Long id, String productCode, String requestPayload, String responsePayload, String status) {
        this.id = id;
        this.productCode = productCode;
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

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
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