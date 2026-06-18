package com.tezza.gatewayservice.saga.userservice.dto;

public class TotpEnableRequestDTO {
    private String code;

    public TotpEnableRequestDTO() {
    }

    public TotpEnableRequestDTO(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
