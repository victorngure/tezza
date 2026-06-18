package com.tezza.gatewayservice.saga.loanservice.dto;

import java.io.Serializable;

public class LoanDisbursementStatusRequestDTO implements Serializable {
    private Long id;
    private String loanApplicationReference;
    private Long loanApplicationId;
    private String requestPayload;
    private String responsePayload;
    private String status;

    public LoanDisbursementStatusRequestDTO() {}

    public LoanDisbursementStatusRequestDTO(Long id, String loanApplicationReference, Long loanApplicationId, String requestPayload, String responsePayload, String status) {
        this.id = id;
        this.loanApplicationReference = loanApplicationReference;
        this.loanApplicationId = loanApplicationId;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLoanApplicationReference() { return loanApplicationReference; }
    public void setLoanApplicationReference(String loanApplicationReference) { this.loanApplicationReference = loanApplicationReference; }

    public Long getLoanApplicationId() { return loanApplicationId; }
    public void setLoanApplicationId(Long loanApplicationId) { this.loanApplicationId = loanApplicationId; }

    public String getRequestPayload() { return requestPayload; }
    public void setRequestPayload(String requestPayload) { this.requestPayload = requestPayload; }

    public String getResponsePayload() { return responsePayload; }
    public void setResponsePayload(String responsePayload) { this.responsePayload = responsePayload; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "LoanDisbursementStatusRequestDTO{" +
                "id=" + id +
                ", loanApplicationReference='" + loanApplicationReference + '\'' +
                ", loanApplicationId=" + loanApplicationId +
                ", requestPayload='" + requestPayload + '\'' +
                ", responsePayload='" + responsePayload + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

