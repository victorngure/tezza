package com.tezza.gatewayservice.saga.loanservice.dto;

import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.io.Serializable;
import java.util.Date;

public class RepaymentScheduleRequestDTO extends GenericDTO implements Serializable {
    private Long id;
    private String loanApplicationReference;
    private Long loanContractId;
    private String requestPayload;
    private String responsePayload;
    private String status;

    public RepaymentScheduleRequestDTO() {}

    public RepaymentScheduleRequestDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                       Long id, String loanApplicationReference, Long loanContractId,
                                       String requestPayload, String responsePayload, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanApplicationReference = loanApplicationReference;
        this.loanContractId = loanContractId;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLoanApplicationReference() { return loanApplicationReference; }
    public void setLoanApplicationReference(String loanApplicationReference) { this.loanApplicationReference = loanApplicationReference; }

    public Long getLoanContractId() { return loanContractId; }
    public void setLoanContractId(Long loanContractId) { this.loanContractId = loanContractId; }

    public String getRequestPayload() { return requestPayload; }
    public void setRequestPayload(String requestPayload) { this.requestPayload = requestPayload; }

    public String getResponsePayload() { return responsePayload; }
    public void setResponsePayload(String responsePayload) { this.responsePayload = responsePayload; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

