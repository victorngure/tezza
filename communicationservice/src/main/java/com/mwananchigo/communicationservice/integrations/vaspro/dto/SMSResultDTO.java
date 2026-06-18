package com.mwananchigo.communicationservice.integrations.vaspro.dto;

public class SMSResultDTO {

    private String referenceId;
    private String requestTimeStamp;
    private String operation;
    private String recipients;
    private String cpId;
    private String correlator;
    private String deliveryStatus;
    private String deliveryStatusType;
    private String unique_id;

    public SMSResultDTO() {
    }

    public SMSResultDTO(String referenceId, String requestTimeStamp, String operation,
                        String recipients, String cpId, String correlator,
                        String deliveryStatus, String deliveryStatusType,
                        String unique_id) {
        this.referenceId = referenceId;
        this.requestTimeStamp = requestTimeStamp;
        this.operation = operation;
        this.recipients = recipients;
        this.cpId = cpId;
        this.correlator = correlator;
        this.deliveryStatus = deliveryStatus;
        this.deliveryStatusType = deliveryStatusType;
        this.unique_id = unique_id;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getRequestTimeStamp() {
        return requestTimeStamp;
    }

    public void setRequestTimeStamp(String requestTimeStamp) {
        this.requestTimeStamp = requestTimeStamp;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getRecipients() {
        return recipients;
    }

    public void setRecipients(String recipients) {
        this.recipients = recipients;
    }

    public String getCpId() {
        return cpId;
    }

    public void setCpId(String cpId) {
        this.cpId = cpId;
    }

    public String getCorrelator() {
        return correlator;
    }

    public void setCorrelator(String correlator) {
        this.correlator = correlator;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public String getDeliveryStatusType() {
        return deliveryStatusType;
    }

    public void setDeliveryStatusType(String deliveryStatusType) {
        this.deliveryStatusType = deliveryStatusType;
    }

    public String getUnique_id() {
        return unique_id;
    }

    public void setUnique_id(String unique_id) {
        this.unique_id = unique_id;
    }

    @Override
    public String toString() {
        return "SMSResultDTO{" +
                "referenceId='" + referenceId + '\'' +
                ", requestTimeStamp='" + requestTimeStamp + '\'' +
                ", operation='" + operation + '\'' +
                ", recipients='" + recipients + '\'' +
                ", cpId='" + cpId + '\'' +
                ", correlator='" + correlator + '\'' +
                ", deliveryStatus='" + deliveryStatus + '\'' +
                ", deliveryStatusType='" + deliveryStatusType + '\'' +
                ", unique_id='" + unique_id + '\'' +
                '}';
    }
}
