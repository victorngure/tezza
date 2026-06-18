package com.mwananchigo.dispatcher.integration.mpesa.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class B2CRequestDTO {
    @JsonProperty("OriginatorConversationID")
    private String originatorConversationID;

    @JsonProperty("InitiatorName")
    private String initiatorName;

    @JsonProperty("SecurityCredential")
    private String securityCredential;

    @JsonProperty("CommandID")
    private String commandID;

    @JsonProperty("Amount")
    private String amount;

    @JsonProperty("PartyA")
    private String partyA;

    @JsonProperty("PartyB")
    private String partyB;

    @JsonProperty("Remarks")
    private String remarks;

    @JsonProperty("QueueTimeOutURL")
    private String queueTimeOutURL;

    @JsonProperty("ResultURL")
    private String resultURL;

    @JsonProperty("occasion")
    private String occasion;

    public  B2CRequestDTO() {

    }

    public B2CRequestDTO(String originatorConversationID, String initiatorName, String securityCredential,
                         String commandID, String amount, String partyA, String partyB, String remarks,
                         String queueTimeOutURL, String resultURL, String occasion) {
        this.originatorConversationID = originatorConversationID;
        this.initiatorName = initiatorName;
        this.securityCredential = securityCredential;
        this.commandID = commandID;
        this.amount = amount;
        this.partyA = partyA;
        this.partyB = partyB;
        this.remarks = remarks;
        this.queueTimeOutURL = queueTimeOutURL;
        this.resultURL = resultURL;
        this.occasion = occasion;
    }

    public String getOriginatorConversationID() {
        return originatorConversationID;
    }

    public void setOriginatorConversationID(String originatorConversationID) {
        this.originatorConversationID = originatorConversationID;
    }

    public String getInitiatorName() {
        return initiatorName;
    }

    public void setInitiatorName(String initiatorName) {
        this.initiatorName = initiatorName;
    }

    public String getSecurityCredential() {
        return securityCredential;
    }

    public void setSecurityCredential(String securityCredential) {
        this.securityCredential = securityCredential;
    }

    public String getCommandID() {
        return commandID;
    }

    public void setCommandID(String commandID) {
        this.commandID = commandID;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getPartyA() {
        return partyA;
    }

    public void setPartyA(String partyA) {
        this.partyA = partyA;
    }

    public String getPartyB() {
        return partyB;
    }

    public void setPartyB(String partyB) {
        this.partyB = partyB;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getQueueTimeOutURL() {
        return queueTimeOutURL;
    }

    public void setQueueTimeOutURL(String queueTimeOutURL) {
        this.queueTimeOutURL = queueTimeOutURL;
    }

    public String getResultURL() {
        return resultURL;
    }

    public void setResultURL(String resultURL) {
        this.resultURL = resultURL;
    }

    public String getOccasion() {
        return occasion;
    }

    public void setOccasion(String occasion) {
        this.occasion = occasion;
    }

    @Override
    public String toString() {
        return "B2CRequestDTO{" +
                "originatorConversationID='" + originatorConversationID + '\'' +
                ", initiatorName='" + initiatorName + '\'' +
                ", securityCredential='" + securityCredential + '\'' +
                ", commandID='" + commandID + '\'' +
                ", amount='" + amount + '\'' +
                ", partyA='" + partyA + '\'' +
                ", partyB='" + partyB + '\'' +
                ", remarks='" + remarks + '\'' +
                ", queueTimeOutURL='" + queueTimeOutURL + '\'' +
                ", resultURL='" + resultURL + '\'' +
                ", occasion='" + occasion + '\'' +
                '}';
    }
}
