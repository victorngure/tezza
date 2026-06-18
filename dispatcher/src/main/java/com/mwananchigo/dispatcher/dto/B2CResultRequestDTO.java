package com.mwananchigo.dispatcher.dto;

import com.mwananchigo.dispatcher.shared.generic.GenericDTO;

import java.util.Date;

public class B2CResultRequestDTO extends GenericDTO {
    private Long id;

    private String loanNumber;

    private String transactionId;

    private String requestPayload;

    private String responsePayload;

    private String status;

    private String originatorConversationId;

    public B2CResultRequestDTO() {
        //
    }

    public B2CResultRequestDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                               Long id, String loanNumber, String transactionId,
                               String requestPayload, String responsePayload, String status,
                               String originatorConversationId) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanNumber = loanNumber;
        this.transactionId = transactionId;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.status = status;
        this.originatorConversationId = originatorConversationId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLoanNumber() {
        return loanNumber;
    }

    public void setLoanNumber(String loanNumber) {
        this.loanNumber = loanNumber;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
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

    public String getOriginatorConversationId() {
        return originatorConversationId;
    }

    public void setOriginatorConversationId(String originatorConversationId) {
        this.originatorConversationId = originatorConversationId;
    }

    @Override
    public String toString() {
        return "B2CResultRequestDTO{" +
                "id=" + id +
                ", loanNumber='" + loanNumber + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", requestPayload='" + requestPayload + '\'' +
                ", responsePayload='" + responsePayload + '\'' +
                ", status='" + status + '\'' +
                ", originatorConversationId='" + originatorConversationId + '\'' +
                '}';
    }
}
