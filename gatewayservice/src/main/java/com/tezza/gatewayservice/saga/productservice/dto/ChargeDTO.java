package com.tezza.gatewayservice.saga.productservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.io.Serializable;
import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChargeDTO extends GenericDTO implements Serializable {
    private Long id;
    private String code;
    private String description;
    private String method;
    private BigDecimal amount;
    private BigDecimal percentage;
    private ProductDTO product;

    public ChargeDTO() {}

    public ChargeDTO(
            Long id,
            String code,
            String description,
            String method,
            BigDecimal amount,
            BigDecimal percentage,
            ProductDTO product) {
        this.id = id;
        this.code = code;
        this.description = description;
        this.method = method;
        this.amount = amount;
        this.percentage = percentage;
        this.product = product;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public BigDecimal getPercentage() { return percentage; }
    public void setPercentage(BigDecimal percentage) { this.percentage = percentage; }

    public ProductDTO getProduct() { return product; }

    public void setProduct(ProductDTO product) { this.product = product; }

    @Override
    public String toString() {
        return "ChargeDTO{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", description='" + description + '\'' +
                ", method='" + method + '\'' +
                ", amount=" + amount +
                ", percentage=" + percentage +
                ", product=" + product +
                '}';
    }
}