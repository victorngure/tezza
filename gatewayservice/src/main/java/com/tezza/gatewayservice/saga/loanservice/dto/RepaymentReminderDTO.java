package com.tezza.gatewayservice.saga.loanservice.dto;

import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.util.Date;

public class RepaymentReminderDTO extends GenericDTO {
    private Long id;
    private String name;
    private String description;
    private Integer daysOffset;
    private String templateCode;
    private Boolean active;

    public RepaymentReminderDTO() {
    }

    public RepaymentReminderDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                Long id, String name, String description, Integer daysOffset,
                                String templateCode, Boolean active) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.name = name;
        this.description = description;
        this.daysOffset = daysOffset;
        this.templateCode = templateCode;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public RepaymentReminderDTO setId(Long id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public RepaymentReminderDTO setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public RepaymentReminderDTO setDescription(String description) {
        this.description = description;
        return this;
    }

    public Integer getDaysOffset() {
        return daysOffset;
    }

    public RepaymentReminderDTO setDaysOffset(Integer daysOffset) {
        this.daysOffset = daysOffset;
        return this;
    }

    public String getTemplateCode() {
        return templateCode;
    }

    public RepaymentReminderDTO setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }

    public Boolean getActive() {
        return active;
    }

    public RepaymentReminderDTO setActive(Boolean active) {
        this.active = active;
        return this;
    }
}
