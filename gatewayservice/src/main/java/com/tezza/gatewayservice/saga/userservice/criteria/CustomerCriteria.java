package com.tezza.gatewayservice.saga.userservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LocalDateFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class CustomerCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter customerNumber;
    private StringFilter fullNames;
    private StringFilter nationalId;
    private StringFilter phoneNumber;
    private LocalDateFilter dob;
    private StringFilter status;
    private Boolean distinct;

    public CustomerCriteria() {
    }

    public CustomerCriteria(CustomerCriteria other) {
        super(other);
        if (other == null) {
            return;
        }
        this.id = other.id == null ? null : other.id.copy();
        this.customerNumber = other.customerNumber == null ? null : other.customerNumber.copy();
        this.fullNames = other.fullNames == null ? null : other.fullNames.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.dob = other.dob == null ? null : other.dob.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    @Override
    public CustomerCriteria copy() {
        return new CustomerCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(StringFilter customerNumber) {
        this.customerNumber = customerNumber;
    }

    public StringFilter getFullNames() {
        return fullNames;
    }

    public void setFullNames(StringFilter fullNames) {
        this.fullNames = fullNames;
    }

    public StringFilter getNationalId() {
        return nationalId;
    }

    public void setNationalId(StringFilter nationalId) {
        this.nationalId = nationalId;
    }

    public StringFilter getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(StringFilter phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDateFilter getDob() {
        return dob;
    }

    public void setDob(LocalDateFilter dob) {
        this.dob = dob;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
