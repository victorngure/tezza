package com.tezza.gatewayservice.saga.dispatcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class C2BPaybillResultDTO {
    @JsonProperty("TransactionType")
    private String transactionType;

    @JsonProperty("TransID")
    private String transID;

    @JsonProperty("TransTime")
    private String transTime;

    @JsonProperty("TransAmount")
    private String transAmount;

    @JsonProperty("BusinessShortCode")
    private String businessShortCode;

    @JsonProperty("BillRefNumber")
    private String billRefNumber;

    @JsonProperty("InvoiceNumber")
    private String invoiceNumber;

    @JsonProperty("OrgAccountBalance")
    private String orgAccountBalance;

    @JsonProperty("ThirdPartyTransID")
    private String thirdPartyTransID;

    @JsonProperty("MSISDN")
    private String msisdn;

    @JsonProperty("FirstName")
    private String firstName;

    public C2BPaybillResultDTO() {
    }

    public C2BPaybillResultDTO(String transactionType, String transID, String transTime,
                               String transAmount, String businessShortCode, String billRefNumber,
                               String invoiceNumber, String orgAccountBalance, String thirdPartyTransID,
                               String msisdn, String firstName) {
        this.transactionType = transactionType;
        this.transID = transID;
        this.transTime = transTime;
        this.transAmount = transAmount;
        this.businessShortCode = businessShortCode;
        this.billRefNumber = billRefNumber;
        this.invoiceNumber = invoiceNumber;
        this.orgAccountBalance = orgAccountBalance;
        this.thirdPartyTransID = thirdPartyTransID;
        this.msisdn = msisdn;
        this.firstName = firstName;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getTransID() {
        return transID;
    }

    public void setTransID(String transID) {
        this.transID = transID;
    }

    public String getTransTime() {
        return transTime;
    }

    public void setTransTime(String transTime) {
        this.transTime = transTime;
    }

    public String getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(String transAmount) {
        this.transAmount = transAmount;
    }

    public String getBusinessShortCode() {
        return businessShortCode;
    }

    public void setBusinessShortCode(String businessShortCode) {
        this.businessShortCode = businessShortCode;
    }

    public String getBillRefNumber() {
        return billRefNumber;
    }

    public void setBillRefNumber(String billRefNumber) {
        this.billRefNumber = billRefNumber;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getOrgAccountBalance() {
        return orgAccountBalance;
    }

    public void setOrgAccountBalance(String orgAccountBalance) {
        this.orgAccountBalance = orgAccountBalance;
    }

    public String getThirdPartyTransID() {
        return thirdPartyTransID;
    }

    public void setThirdPartyTransID(String thirdPartyTransID) {
        this.thirdPartyTransID = thirdPartyTransID;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public String toString() {
        return "C2BPaybillResultDTO{" +
                "transactionType='" + transactionType + '\'' +
                ", transID='" + transID + '\'' +
                ", transTime='" + transTime + '\'' +
                ", transAmount='" + transAmount + '\'' +
                ", businessShortCode='" + businessShortCode + '\'' +
                ", billRefNumber='" + billRefNumber + '\'' +
                ", invoiceNumber='" + invoiceNumber + '\'' +
                ", orgAccountBalance='" + orgAccountBalance + '\'' +
                ", thirdPartyTransID='" + thirdPartyTransID + '\'' +
                ", msisdn='" + msisdn + '\'' +
                ", firstName='" + firstName + '\'' +
                '}';
    }
}
