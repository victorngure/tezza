package com.tezza.gatewayservice.saga.ussdservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "ussd_session")
public class UssdSession {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ussd_session_seq")
    @SequenceGenerator(name = "ussd_session_seq", sequenceName = "ussd_session_seq",
            allocationSize = 1)
    @Column(name = "id")
    private Long id;

    @Column(nullable = false, unique = true)
    private String sessionId;

    @Column(nullable = false)
    private String msisdn;

    @Column(nullable = false)
    private String currentState;

    @Column(length = 1000)
    private String stateHistory;

    @Column(nullable = false)
    private LocalDateTime expiresAt;

    @Column(nullable = false)
    private boolean authRequired = false;

    // Dedicated phone-check column (keep only this)
    @Column(name = "phone_checked", nullable = true)
    private Boolean phoneChecked;

    @Column(name = "ussd_temp_data",columnDefinition = "TEXT")
    private String ussdTempData;

    @Column(name = "temp_data",columnDefinition = "TEXT")
    private String tempData;

    @Column(name = "ussdToken",columnDefinition = "TEXT")
    private String ussdToken;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    public Date createdAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yayyy-MM-dd HH:mm:ss")
    @UpdateTimestamp
    @Column(name = "modified_at")
    public Date modifiedAt;

    public UssdSession(String msisdn, String currentState, String stateHistory, LocalDateTime expiresAt, boolean authRequired,
                       Boolean phoneChecked, String ussdTempData, String tempData, String ussdToken, String sessionId) {
        this.msisdn = msisdn;
        this.currentState = currentState;
        this.stateHistory = stateHistory;
        this.expiresAt = expiresAt;
        this.authRequired = authRequired;
        this.phoneChecked = phoneChecked;
        this.ussdTempData = ussdTempData;
        this.tempData = tempData;
        this.ussdToken = ussdToken;
        this.sessionId = sessionId;
    }

    public UssdSession() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getCurrentState() {
        return currentState;
    }

    public void setCurrentState(String currentState) {
        this.currentState = currentState;
    }

    public String getStateHistory() {
        return stateHistory;
    }

    public void setStateHistory(String stateHistory) {
        this.stateHistory = stateHistory;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isAuthRequired() {
        return authRequired;
    }

    public void setAuthRequired(boolean authRequired) {
        this.authRequired = authRequired;
    }

    public Boolean getPhoneChecked() {
        return phoneChecked;
    }

    public void setPhoneChecked(Boolean phoneChecked) {
        this.phoneChecked = phoneChecked;
    }

    public String getUssdTempData() { return ussdTempData; }

    public void setUssdTempData(String ussdTempData) { this.ussdTempData = ussdTempData; }

    public String getTempData() {
        return tempData;
    }

    public void setTempData(String tempData) {
        this.tempData = tempData;
    }

    public String getUssdToken() { return ussdToken; }

    public void setUssdToken(String ussdToken) { this.ussdToken = ussdToken; }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(Date modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    @Override
    public String toString() {
        return "UssdSession{" +
                "id=" + id +
                ", sessionId='" + sessionId + '\'' +
                ", msisdn='" + msisdn + '\'' +
                ", currentState='" + currentState + '\'' +
                ", stateHistory='" + stateHistory + '\'' +
                ", ussdTempData=" + ussdTempData +
                ", tempData='" + tempData + '\'' +
                ", expiresAt=" + expiresAt +
                ", authRequired=" + authRequired +
                ", phoneChecked=" + phoneChecked +
                ", ussdToken=" + ussdToken +
                ", createdAt=" + createdAt +
                ", modifiedAt=" + modifiedAt +
                '}';
    }
}


