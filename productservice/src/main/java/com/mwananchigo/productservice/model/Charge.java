package com.mwananchigo.productservice.model;

import com.mwananchigo.productservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;

@Entity
@Table(name = "charges")
@Builder
public class Charge extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "charge_seq")
    @SequenceGenerator(
            name = "charge_seq",
            sequenceName = "charge_sequence",
            allocationSize = 1
    )
    private Long id;

    @Column(name = "charge_code", nullable = false)
    private String code;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "method", nullable = false)
    private String method;

    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "percentage")
    private BigDecimal percentage;

    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;

    // Constructors
    public Charge() {}

    public Charge(Long id, String code, String description, String method, BigDecimal amount, BigDecimal percentage, Product product) {
        this.id = id;
        this.code = code;
        this.description = description;
        this.method = method;
        this.amount = amount;
        this.percentage = percentage;
        this.product = product;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getPercentage() {
        return percentage;
    }

    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "Charge{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", description='" + description + '\'' +
                ", method='" + method + '\'' +
                ", amount=" + amount +
                ", percentage=" + percentage +
                ", product=" + (product != null ? product.getId() : null) +
                '}';
    }
}
