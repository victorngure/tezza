package com.mwananchigo.dispatcher.model;

import com.mwananchigo.dispatcher.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.util.Date;

@Entity
@Table(name = "b2c_result_requests")
public class B2CResultRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "b2c_result_request_seq")
    @SequenceGenerator(
            name = "b2c_result_request_seq",
            sequenceName = "b2c_result_request_seq",
            allocationSize = 1
    )
    private Long id;

    private String loanNumber;

    private String transactionId;

    private String originatorConversationId;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    public B2CResultRequest() {
        //
    }

    public B2CResultRequest(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                            Long id, String loanNumber, String transactionId, String originatorConversationId,
                            String requestPayload, String responsePayload, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanNumber = loanNumber;
        this.transactionId = transactionId;
        this.originatorConversationId = originatorConversationId;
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
}
