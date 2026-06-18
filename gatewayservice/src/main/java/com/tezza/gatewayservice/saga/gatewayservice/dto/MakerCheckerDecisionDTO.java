package com.tezza.gatewayservice.saga.gatewayservice.dto;

public class MakerCheckerDecisionDTO {
    private String remarks;

    public MakerCheckerDecisionDTO() {
        //
    }

    public MakerCheckerDecisionDTO(String remarks) {
        this.remarks = remarks;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
