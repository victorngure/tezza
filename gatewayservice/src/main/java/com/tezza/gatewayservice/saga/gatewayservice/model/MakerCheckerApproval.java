package com.tezza.gatewayservice.saga.gatewayservice.model;

import com.tezza.gatewayservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "maker_checker_approval")
public class MakerCheckerApproval extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "maker_checker_approval_seq")
    @SequenceGenerator(
            name = "maker_checker_approval_seq",
            sequenceName = "maker_checker_approval_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private MakerCheckerRequest makerCheckerRequest;

    private Integer level;

    private String role;

    private Long approverId;

    private String approverName;

    private String approverUsername;

    private String status;

    private String remarks;

    public MakerCheckerApproval() {
        //
    }

    public MakerCheckerApproval(Date createdAt, Date modifiedAt, String createdBy,
                                String modifiedBy, Long id, MakerCheckerRequest makerCheckerRequest,
                                Integer level, String role, Long approverId, String approverName,
                                String approverUsername, String status, String remarks) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.makerCheckerRequest = makerCheckerRequest;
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

    public MakerCheckerRequest getMakerCheckerRequest() {
        return makerCheckerRequest;
    }

    public void setMakerCheckerRequest(MakerCheckerRequest makerCheckerRequest) {
        this.makerCheckerRequest = makerCheckerRequest;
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
