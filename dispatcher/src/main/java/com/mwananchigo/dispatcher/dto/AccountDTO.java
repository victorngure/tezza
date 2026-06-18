package com.mwananchigo.dispatcher.dto;

import com.mwananchigo.dispatcher.shared.generic.GenericDTO;

import java.math.BigDecimal;
import java.util.Date;

public class AccountDTO extends GenericDTO {
    private Long id;

    private String accountNumber;

    private String accountName;

    private String accountType;

    private String status;

    private BigDecimal workingAccountAvailable;

    private BigDecimal utilityAccountAvailable;

    private BigDecimal chargesPaidAccountAvailable;

    private BigDecimal merchantAccountAvailable;

    public AccountDTO() {
        //
    }

    public AccountDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                      Long id, String accountNumber, String accountName, String accountType, String status,
                      BigDecimal workingAccountAvailable, BigDecimal utilityAccountAvailable,
                      BigDecimal chargesPaidAccountAvailable, BigDecimal merchantAccountAvailable) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.accountType = accountType;
        this.status = status;
        this.workingAccountAvailable = workingAccountAvailable;
        this.utilityAccountAvailable = utilityAccountAvailable;
        this.chargesPaidAccountAvailable = chargesPaidAccountAvailable;
        this.merchantAccountAvailable = merchantAccountAvailable;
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

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    @Override
    public String toString() {
        return "AccountDTO{" +
                "id=" + id +
                ", accountNumber='" + accountNumber + '\'' +
                ", accountName='" + accountName + '\'' +
                ", accountType='" + accountType + '\'' +
                ", status='" + status + '\'' +
                ", workingAccountAvailable=" + workingAccountAvailable +
                ", utilityAccountAvailable=" + utilityAccountAvailable +
                ", chargesPaidAccountAvailable=" + chargesPaidAccountAvailable +
                ", merchantAccountAvailable=" + merchantAccountAvailable +
                '}';
    }
}
