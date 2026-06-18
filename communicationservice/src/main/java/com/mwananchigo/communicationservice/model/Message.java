package com.mwananchigo.communicationservice.model;

import com.mwananchigo.communicationservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "message")
public class Message extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "message_seq")
    @SequenceGenerator(
            name = "message_seq",
            sequenceName = "message_sequence",
            allocationSize = 1
    )
    private Long id;

    private String phoneNumber;
    private String fcmToken;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    private String status;
    private String channel;

    private String requestId;

    private Integer retryCount;
    @Column(name = "is_read")
    private Boolean read;
    private LocalDateTime readAt;

    private LocalDateTime scheduledTime;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    @Column(name = "callback_payload", columnDefinition = "TEXT")
    private String callbackPayload;

    public Message() {
        //
    }

    public Message(
            Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
            Long id, String phoneNumber, String fcmToken, String message, String status, String channel, LocalDateTime scheduledTime,
            String requestPayload, String responsePayload, String callbackPayload, String requestId,
            Integer retryCount, Boolean read, LocalDateTime readAt) {

        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.phoneNumber = phoneNumber;
        this.fcmToken = fcmToken;
        this.message = message;
        this.status = status;
        this.channel = channel;
        this.scheduledTime = scheduledTime;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.callbackPayload = callbackPayload;
        this.requestId = requestId;
        this.retryCount = retryCount;
        this.read = read;
        this.readAt = readAt;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getChannel() {
        return channel;
    }
    public void setChannel(String channel) {
        this.channel = channel;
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

    public String getCallbackPayload() {
        return callbackPayload;
    }
    public void setCallbackPayload(String callbackPayload) {
        this.callbackPayload = callbackPayload;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }
    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public Integer getRetryCount() { return retryCount; }
    public void setRetryCount(Integer retryCount) { this.retryCount = retryCount; }

    public Boolean getRead() {
        return read;
    }

    public void setRead(Boolean read) {
        this.read = read;
    }

    public LocalDateTime getReadAt() {
        return readAt;
    }

    public void setReadAt(LocalDateTime readAt) {
        this.readAt = readAt;
    }
}
