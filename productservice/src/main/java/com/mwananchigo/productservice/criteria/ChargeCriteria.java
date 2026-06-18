package com.mwananchigo.productservice.criteria;

import com.mwananchigo.productservice.shared.generic.GenericCriteria;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;
import tech.jhipster.service.filter.BigDecimalFilter;
import org.springdoc.core.annotations.ParameterObject;

import java.io.Serializable;

@ParameterObject
public class ChargeCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter code;
    private StringFilter description;
    private StringFilter method;
    private BigDecimalFilter amount;
    private BigDecimalFilter percentage;
    private LongFilter productId;
    private Boolean distinct;

    public ChargeCriteria() {}

    public ChargeCriteria(ChargeCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.code = other.code == null ? null : other.code.copy();
        this.description = other.description == null ? null : other.description.copy();
        this.method = other.method == null ? null : other.method.copy();
        this.amount = other.amount == null ? null : other.amount.copy();
        this.percentage = other.percentage == null ? null : other.percentage.copy();
        this.productId = other.productId == null ? null : other.productId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ChargeCriteria copy() {
        return new ChargeCriteria(this);
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }

    public StringFilter getCode() { return code; }
    public void setCode(StringFilter code) { this.code = code; }

    public StringFilter getDescription() { return description; }
    public void setDescription(StringFilter description) { this.description = description; }

    public StringFilter getMethod() { return method; }
    public void setMethod(StringFilter method) { this.method = method; }

    public BigDecimalFilter getAmount() { return amount; }
    public void setAmount(BigDecimalFilter amount) { this.amount = amount; }

    public BigDecimalFilter getPercentage() { return percentage; }
    public void setPercentage(BigDecimalFilter percentage) { this.percentage = percentage; }

    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    public LongFilter getProductId() { return productId; }

    public void setProductId(LongFilter productId) { this.productId = productId; }
}