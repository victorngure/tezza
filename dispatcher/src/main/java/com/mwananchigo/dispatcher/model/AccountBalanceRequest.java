package com.mwananchigo.dispatcher.model;

import com.mwananchigo.dispatcher.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "account_balance_requests")
public class AccountBalanceRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_balance_requests_seq")
    @SequenceGenerator(
            name = "account_balance_requests_seq",
            sequenceName = "account_balance_requests_seq",
            allocationSize = 1
    )
    private Long id;

    private String accountNumber;

    private String status;

    private Boolean callbackReceived;

    private String originatorConversationID;

    private String conversationID;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    @Column(name = "callback_body", columnDefinition = "TEXT")
    private String callbackBody;

    private String responseDescription;

    public AccountBalanceRequest() {
        //
    }

    public AccountBalanceRequest(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                 String accountNumber, String status, Boolean callbackReceived,
                                 String requestPayload, String responsePayload, String callbackBody,
                                 String originatorConversationID, String conversationID, String responseDescription) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.accountNumber = accountNumber;
        this.status = status;
        this.callbackReceived = callbackReceived;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.callbackBody = callbackBody;
        this.originatorConversationID = originatorConversationID;
        this.conversationID = conversationID;
        this.responseDescription = responseDescription;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Boolean getCallbackReceived() { return callbackReceived; }
    public void setCallbackReceived(Boolean callbackReceived) { this.callbackReceived = callbackReceived; }

    public String getRequestPayload() { return requestPayload; }
    public void setRequestPayload(String requestPayload) { this.requestPayload = requestPayload; }

    public String getResponsePayload() { return responsePayload; }
    public void setResponsePayload(String responsePayload) { this.responsePayload = responsePayload; }

    public String getCallbackBody() { return callbackBody; }
    public void setCallbackBody(String callbackBody) { this.callbackBody = callbackBody; }

    public String getOriginatorConversationID() { return originatorConversationID; }
    public void setOriginatorConversationID(String originatorConversationID) { this.originatorConversationID = originatorConversationID; }

    public String getConversationID() { return conversationID; }
    public void setConversationID(String conversationID) { this.conversationID = conversationID; }

    public String getResponseDescription() { return responseDescription; }
    public void setResponseDescription(String responseDescription) { this.responseDescription = responseDescription; }
}
