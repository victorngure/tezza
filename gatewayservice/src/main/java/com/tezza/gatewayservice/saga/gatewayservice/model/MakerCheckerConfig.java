package com.tezza.gatewayservice.saga.gatewayservice.model;

import com.tezza.gatewayservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "maker_checker_config")
public class MakerCheckerConfig extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "maker_checker_config_seq")
    @SequenceGenerator(
            name = "maker_checker_config_seq",
            sequenceName = "maker_checker_config_sequence",
            allocationSize = 1
    )
    private Long id;
    private String operationKey;
    private Integer totalLevels;
    private String status;
    private Boolean allowSameUser;
    private Boolean allowMultiplePendingRequestsPerCreator;

    public MakerCheckerConfig(){
        //
    }

    public MakerCheckerConfig(Date createdAt, Date modifiedAt, String createdBy,
                              String modifiedBy, Long id, String operationKey,
                              Integer totalLevels, String status, Boolean allowSameUser,
                              Boolean allowMultiplePendingRequestsPerCreator) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.operationKey = operationKey;
        this.totalLevels = totalLevels;
        this.status = status;
        this.allowSameUser = allowSameUser;
        this.allowMultiplePendingRequestsPerCreator = allowMultiplePendingRequestsPerCreator;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOperationKey() {
        return operationKey;
    }

    public void setOperationKey(String operationKey) {
        this.operationKey = operationKey;
    }

    public Integer getTotalLevels() {
        return totalLevels;
    }

    public void setTotalLevels(Integer totalLevels) {
        this.totalLevels = totalLevels;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getAllowSameUser() {
        return allowSameUser;
    }

    public void setAllowSameUser(Boolean allowSameUser) {
        this.allowSameUser = allowSameUser;
    }

    public Boolean getAllowMultiplePendingRequestsPerCreator() {
        return allowMultiplePendingRequestsPerCreator;
    }

    public void setAllowMultiplePendingRequestsPerCreator(Boolean allowMultiplePendingRequestsPerCreator) {
        this.allowMultiplePendingRequestsPerCreator = allowMultiplePendingRequestsPerCreator;
    }
}
