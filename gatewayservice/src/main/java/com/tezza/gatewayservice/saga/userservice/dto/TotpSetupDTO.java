package com.tezza.gatewayservice.saga.userservice.dto;

public class TotpSetupDTO {
    private String secret;
    private String manualEntryKey;
    private String otpauthUrl;

    public TotpSetupDTO() {
    }

    public TotpSetupDTO(String secret, String manualEntryKey, String otpauthUrl) {
        this.secret = secret;
        this.manualEntryKey = manualEntryKey;
        this.otpauthUrl = otpauthUrl;
    }

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getManualEntryKey() {
        return manualEntryKey;
    }

    public void setManualEntryKey(String manualEntryKey) {
        this.manualEntryKey = manualEntryKey;
    }

    public String getOtpauthUrl() {
        return otpauthUrl;
    }

    public void setOtpauthUrl(String otpauthUrl) {
        this.otpauthUrl = otpauthUrl;
    }
}
