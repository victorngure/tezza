package com.mwananchigo.loanservice.criteria;

import com.mwananchigo.loanservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class RepaymentReminderCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter name;
    private StringFilter description;
    private IntegerFilter daysOffset;
    private StringFilter templateCode;
    private BooleanFilter active;
    private Boolean distinct;

    public RepaymentReminderCriteria() {
    }

    public RepaymentReminderCriteria(RepaymentReminderCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.name = other.name == null ? null : other.name.copy();
        this.description = other.description == null ? null : other.description.copy();
        this.daysOffset = other.daysOffset == null ? null : other.daysOffset.copy();
        this.templateCode = other.templateCode == null ? null : other.templateCode.copy();
        this.active = other.active == null ? null : other.active.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getName() {
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public StringFilter getDescription() {
        return description;
    }

    public void setDescription(StringFilter description) {
        this.description = description;
    }

    public IntegerFilter getDaysOffset() {
        return daysOffset;
    }

    public void setDaysOffset(IntegerFilter daysOffset) {
        this.daysOffset = daysOffset;
    }

    public StringFilter getTemplateCode() {
        return templateCode;
    }

    public void setTemplateCode(StringFilter templateCode) {
        this.templateCode = templateCode;
    }

    public BooleanFilter getActive() {
        return active;
    }

    public void setActive(BooleanFilter active) {
        this.active = active;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public RepaymentReminderCriteria copy() {
        return new RepaymentReminderCriteria(this);
    }
}
