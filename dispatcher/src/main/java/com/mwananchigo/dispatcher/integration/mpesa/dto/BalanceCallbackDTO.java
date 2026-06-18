package com.mwananchigo.dispatcher.integration.mpesa.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BalanceCallbackDTO {
    private String transactionID;

    private Integer resultCode;

    private String originatorConversationID;

    private String conversationID;

    private String resultDesc;

    private LocalDateTime completedTime;

    private BigDecimal workingAccountAvailable;

    private BigDecimal utilityAccountAvailable;

    private BigDecimal chargesPaidAccountAvailable;

    private BigDecimal merchantAccountAvailable;

    public BalanceCallbackDTO() {
        //
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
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

    public LocalDateTime getCompletedTime() {
        return completedTime;
    }

    public void setCompletedTime(LocalDateTime completedTime) {
        this.completedTime = completedTime;
    }

    public BigDecimal getWorkingAccountAvailable() {
        return workingAccountAvailable;
    }

    public void setWorkingAccountAvailable(BigDecimal workingAccountAvailable) {
        this.workingAccountAvailable = workingAccountAvailable;
    }

    public BigDecimal getUtilityAccountAvailable() {
        return utilityAccountAvailable;
    }

    public void setUtilityAccountAvailable(BigDecimal utilityAccountAvailable) {
        this.utilityAccountAvailable = utilityAccountAvailable;
    }

    public BigDecimal getChargesPaidAccountAvailable() {
        return chargesPaidAccountAvailable;
    }

    public void setChargesPaidAccountAvailable(BigDecimal chargesPaidAccountAvailable) {
        this.chargesPaidAccountAvailable = chargesPaidAccountAvailable;
    }

    public BigDecimal getMerchantAccountAvailable() {
        return merchantAccountAvailable;
    }

    public void setMerchantAccountAvailable(BigDecimal merchantAccountAvailable) {
        this.merchantAccountAvailable = merchantAccountAvailable;
    }

    public String getResultDesc() {
        return resultDesc;
    }

    public void setResultDesc(String resultDesc) {
        this.resultDesc = resultDesc;
    }

    public BalanceCallbackDTO(String transactionID, Integer resultCode, String originatorConversationID,
                              String conversationID, LocalDateTime completedTime, BigDecimal workingAccountAvailable,
                              BigDecimal utilityAccountAvailable, BigDecimal chargesPaidAccountAvailable, BigDecimal merchantAccountAvailable,
                              String resultDesc) {
        this.transactionID = transactionID;
        this.resultCode = resultCode;
        this.originatorConversationID = originatorConversationID;
        this.conversationID = conversationID;
        this.completedTime = completedTime;
        this.workingAccountAvailable = workingAccountAvailable;
        this.utilityAccountAvailable = utilityAccountAvailable;
        this.chargesPaidAccountAvailable = chargesPaidAccountAvailable;
        this.merchantAccountAvailable = merchantAccountAvailable;
        this.resultDesc = resultDesc;
    }

    @Override
    public String toString() {
        return "BalanceResponseDTO{" +
                "transactionID='" + transactionID + '\'' +
                ", resultCode=" + resultCode +
                ", originatorConversationID='" + originatorConversationID + '\'' +
                ", conversationID='" + conversationID + '\'' +
                ", completedTime=" + completedTime +
                ", workingAccountAvailable=" + workingAccountAvailable +
                ", utilityAccountAvailable=" + utilityAccountAvailable +
                ", chargesPaidAccountAvailable=" + chargesPaidAccountAvailable +
                ", merchantAccountAvailable=" + merchantAccountAvailable +
                ", resultDesc='" + resultDesc + '\'' +
                '}';
    }
}
