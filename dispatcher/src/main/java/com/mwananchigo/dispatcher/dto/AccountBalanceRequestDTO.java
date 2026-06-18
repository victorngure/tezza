package com.mwananchigo.dispatcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mwananchigo.dispatcher.shared.generic.GenericDTO;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class AccountBalanceRequestDTO extends GenericDTO {
    private Long id;

    @NotNull
    private String accountNumber;

    private String status;
    private Boolean callbackReceived;
    private String originatorConversationID;
    private String conversationID;

    @JsonIgnore
    private String requestPayload;
    private String responsePayload;
    private String callbackBody;
    private String responseDescription;

    public AccountBalanceRequestDTO() {
        //
    }

    public AccountBalanceRequestDTO(
            Date createdAt,
            Date modifiedAt,
            String createdBy,
            String modifiedBy,
            Long id,
            String accountNumber,
            String status,
            Boolean callbackReceived,
            String originatorConversationID,
            String conversationID,
            String requestPayload,
            String responsePayload,
            String callbackBody,
            String responseDescription
    ) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.accountNumber = accountNumber;
        this.status = status;
        this.callbackReceived = callbackReceived;
        this.originatorConversationID = originatorConversationID;
        this.conversationID = conversationID;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.callbackBody = callbackBody;
        this.responseDescription = responseDescription;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getCallbackReceived() {
        return callbackReceived;
    }

    public void setCallbackReceived(Boolean callbackReceived) {
        this.callbackReceived = callbackReceived;
    }

    public String getOriginatorConversationID() {
        return originatorConversationID;
    }

    public void setOriginatorConversationID(String originatorConversationID) {
        this.originatorConversationID = originatorConversationID;
    }

    public String getConversationID() {
        return conversationID;
    }

    public void setConversationID(String conversationID) {
        this.conversationID = conversationID;
    }

    @JsonIgnore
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

    public String getCallbackBody() {
        return callbackBody;
    }

    public void setCallbackBody(String callbackBody) {
        this.callbackBody = callbackBody;
    }

    public String getResponseDescription() {
        return responseDescription;
    }

    public void setResponseDescription(String responseDescription) {
        this.responseDescription = responseDescription;
    }
}
