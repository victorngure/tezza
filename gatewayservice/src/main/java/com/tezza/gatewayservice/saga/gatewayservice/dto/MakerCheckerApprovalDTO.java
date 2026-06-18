package com.tezza.gatewayservice.saga.gatewayservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MakerCheckerApprovalDTO extends GenericDTO {
    private Long id;
    private Long makerCheckerRequestId;
    private Integer level;
    private String role;
    private Long approverId;
    private String approverName;
    private String approverUsername;
    private String status;
    private String remarks;

    public MakerCheckerApprovalDTO() {
        //
    }

    public MakerCheckerApprovalDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                   Long id, Long makerCheckerRequestId, Integer level, String role,
                                   Long approverId, String approverName, String approverUsername,
                                   String status, String remarks) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.makerCheckerRequestId = makerCheckerRequestId;
        this.level = level;
        this.role = role;
        this.approverId = approverId;
        this.approverName = approverName;
        this.approverUsername = approverUsername;
        this.status = status;
        this.remarks = remarks;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMakerCheckerRequestId() {
        return makerCheckerRequestId;
    }

    public void setMakerCheckerRequestId(Long makerCheckerRequestId) {
        this.makerCheckerRequestId = makerCheckerRequestId;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getApproverId() {
        return approverId;
    }

    public void setApproverId(Long approverId) {
        this.approverId = approverId;
    }

    public String getApproverName() {
        return approverName;
    }

    public void setApproverName(String approverName) {
        this.approverName = approverName;
    }

    public String getApproverUsername() {
        return approverUsername;
    }

    public void setApproverUsername(String approverUsername) {
        this.approverUsername = approverUsername;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
