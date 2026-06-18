package com.tezza.gatewayservice.saga.gatewayservice.dto;

import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.util.Date;

public class AppVersionPolicyDTO extends GenericDTO {
    private Long id;
    private String platform;
    private Integer minimumSupportedBuildNumber;
    private Integer latestBuildNumber;
    private String updateUrl;
    private String remarks;
    private String status;

    public AppVersionPolicyDTO() {
        //
    }

    public AppVersionPolicyDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy, Long id,
                               String platform, Integer minimumSupportedBuildNumber, Integer latestBuildNumber,
                               String updateUrl, String remarks, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.platform = platform;
        this.minimumSupportedBuildNumber = minimumSupportedBuildNumber;
        this.latestBuildNumber = latestBuildNumber;
        this.updateUrl = updateUrl;
        this.remarks = remarks;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public Integer getMinimumSupportedBuildNumber() {
        return minimumSupportedBuildNumber;
    }

    public void setMinimumSupportedBuildNumber(Integer minimumSupportedBuildNumber) {
        this.minimumSupportedBuildNumber = minimumSupportedBuildNumber;
    }

    public Integer getLatestBuildNumber() {
        return latestBuildNumber;
    }

    public void setLatestBuildNumber(Integer latestBuildNumber) {
        this.latestBuildNumber = latestBuildNumber;
    }

    public String getUpdateUrl() {
        return updateUrl;
    }

    public void setUpdateUrl(String updateUrl) {
        this.updateUrl = updateUrl;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
