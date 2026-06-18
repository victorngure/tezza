package com.tezza.gatewayservice.saga.userservice.dto;

public class TotpVerifyRequestDTO {
    private String code;

    public TotpVerifyRequestDTO() {
    }

    public TotpVerifyRequestDTO(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
