package com.mwananchigo.loanservice.model;

import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.util.Date;

@Entity
@Table(name = "loan_charges")
public class LoanCharges extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "loan_charges_seq")
    @SequenceGenerator(
            name = "loan_charges_seq",
            sequenceName = "loan_charges_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private LoanContract loanContract;

    private Long chargeId;

    private String chargeName;

    private String chargeAmount;

    private String chargeValue;

    private String chargeMethod;

    public LoanCharges() {
    }

    public LoanCharges(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                       Long id, LoanContract loanContract, Long chargeId, String chargeName,
                       String chargeAmount, String chargeValue, String chargeMethod) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanContract = loanContract;
        this.chargeId = chargeId;
        this.chargeName = chargeName;
        this.chargeAmount = chargeAmount;
        this.chargeValue = chargeValue;
        this.chargeMethod = chargeMethod;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LoanContract getLoanContract() {
        return loanContract;
    }

    public void setLoanContract(LoanContract loanContract) {
        this.loanContract = loanContract;
    }

    public Long getChargeId() {
        return chargeId;
    }

    public void setChargeId(Long chargeId) {
        this.chargeId = chargeId;
    }

    public String getChargeName() {
        return chargeName;
    }

    public void setChargeName(String chargeName) {
        this.chargeName = chargeName;
    }

    public String getChargeAmount() {
        return chargeAmount;
    }

    public void setChargeAmount(String chargeAmount) {
        this.chargeAmount = chargeAmount;
    }

    public String getChargeValue() {
        return chargeValue;
    }

    public void setChargeValue(String chargeValue) {
        this.chargeValue = chargeValue;
    }

    public String getChargeMethod() {
        return chargeMethod;
    }

    public void setChargeMethod(String chargeMethod) {
        this.chargeMethod = chargeMethod;
    }
}
