package com.mwananchigo.loanservice.model;

import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "repayment_reminders")
public class RepaymentReminder extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "repayment_reminder_seq")
    @SequenceGenerator(
            name = "repayment_reminder_seq",
            sequenceName = "repayment_reminder_sequence",
            allocationSize = 1
    )
    private Long id;

    private String name;

    private String description;

    private Integer daysOffset;

    private String templateCode;

    private Boolean active = true;

    public RepaymentReminder() {
    }

    public RepaymentReminder(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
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

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDaysOffset() {
        return daysOffset;
    }

    public void setDaysOffset(Integer daysOffset) {
        this.daysOffset = daysOffset;
    }

    public String getTemplateCode() {
        return templateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
