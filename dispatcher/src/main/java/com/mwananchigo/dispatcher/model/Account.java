package com.mwananchigo.dispatcher.model;

import com.mwananchigo.dispatcher.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "accounts")
public class Account extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_seq")
    @SequenceGenerator(
            name = "account_seq",
            sequenceName = "account_seq",
            allocationSize = 1
    )
    private Long id;

    private String accountNumber;

    private String accountName;

    private String accountType;

    private String status;

    private BigDecimal workingAccountAvailable;

    private BigDecimal utilityAccountAvailable;

    private BigDecimal chargesPaidAccountAvailable;

    private BigDecimal merchantAccountAvailable;

    public Account() {
        //
    }

    public Account(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                   String accountNumber, String accountName, String accountType, String status,
                   BigDecimal workingAccountAvailable, BigDecimal utilityAccountAvailable,
            BigDecimal chargesPaidAccountAvailable, BigDecimal merchantAccountAvailable) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.accountType = accountType;
        this.status = status;
        this.workingAccountAvailable = workingAccountAvailable;
        this.utilityAccountAvailable = utilityAccountAvailable;
        this.chargesPaidAccountAvailable = chargesPaidAccountAvailable;
        this.merchantAccountAvailable = merchantAccountAvailable;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getWorkingAccountAvailable() { return workingAccountAvailable; }
    public void setWorkingAccountAvailable(BigDecimal workingAccountAvailable) { this.workingAccountAvailable = workingAccountAvailable; }

    public BigDecimal getUtilityAccountAvailable() { return utilityAccountAvailable; }
    public void setUtilityAccountAvailable(BigDecimal utilityAccountAvailable) { this.utilityAccountAvailable = utilityAccountAvailable; }

    public BigDecimal getChargesPaidAccountAvailable() { return chargesPaidAccountAvailable; }
    public void setChargesPaidAccountAvailable(BigDecimal chargesPaidAccountAvailable) { this.chargesPaidAccountAvailable = chargesPaidAccountAvailable; }

    public BigDecimal getMerchantAccountAvailable() { return merchantAccountAvailable; }
    public void setMerchantAccountAvailable(BigDecimal merchantAccountAvailable) { this.merchantAccountAvailable = merchantAccountAvailable; }
}
