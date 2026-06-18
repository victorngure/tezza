package com.mwananchigo.loanservice.dto;

import com.mwananchigo.loanservice.shared.generic.GenericDTO;
import com.mwananchigo.loanservice.shared.generic.GenericModel;

import java.io.Serializable;
import java.util.Date;

public class LoanChargesDTO extends GenericDTO {

    private Long id;
    private Long loanContractId;
    private Long chargeId;
    private String chargeName;
    private String chargeAmount;
    private String chargeValue;
    private String chargeMethod;

    public LoanChargesDTO() {
    }

    public LoanChargesDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                          Long id, Long loanContractId, Long chargeId, String chargeName,
                          String chargeAmount, String chargeValue, String chargeMethod) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanContractId = loanContractId;
        this.chargeId = chargeId;
        this.chargeName = chargeName;
        this.chargeAmount = chargeAmount;
        this.chargeValue = chargeValue;
        this.chargeMethod = chargeMethod;
    }

    public Long getId() {
        return id;
    }

    public LoanChargesDTO setId(Long id) {
        this.id = id;
        return this;
    }

    public Long getLoanContractId() {
        return loanContractId;
    }

    public LoanChargesDTO setLoanContractId(Long loanContractId) {
        this.loanContractId = loanContractId;
        return this;
    }

    public Long getChargeId() {
        return chargeId;
    }

    public LoanChargesDTO setChargeId(Long chargeId) {
        this.chargeId = chargeId;
        return this;
    }

    public String getChargeName() {
        return chargeName;
    }

    public LoanChargesDTO setChargeName(String chargeName) {
        this.chargeName = chargeName;
        return this;
    }

    public String getChargeAmount() {
        return chargeAmount;
    }

    public LoanChargesDTO setChargeAmount(String chargeAmount) {
        this.chargeAmount = chargeAmount;
        return this;
    }

    public String getChargeValue() {
        return chargeValue;
    }

    public LoanChargesDTO setChargeValue(String chargeValue) {
        this.chargeValue = chargeValue;
        return this;
    }

    public String getChargeMethod() {
        return chargeMethod;
    }

    public LoanChargesDTO setChargeMethod(String chargeMethod) {
        this.chargeMethod = chargeMethod;
        return this;
    }

    @Override
    public String toString() {
        return "LoanChargesDTO{" +
                "id=" + id +
                ", loanContractId=" + loanContractId +
                ", chargeId=" + chargeId +
                ", chargeName='" + chargeName + '\'' +
                ", chargeAmount='" + chargeAmount + '\'' +
                ", chargeValue='" + chargeValue + '\'' +
                ", chargeMethod='" + chargeMethod + '\'' +
                '}';
    }
}