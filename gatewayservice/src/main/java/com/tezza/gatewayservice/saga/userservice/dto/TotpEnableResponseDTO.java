package com.tezza.gatewayservice.saga.userservice.dto;

import java.time.LocalDateTime;
import java.util.List;

public class TotpEnableResponseDTO {
    private Boolean enabled;
    private LocalDateTime enabledAt;
    private List<String> recoveryCodes;

    public TotpEnableResponseDTO() {
    }

    public TotpEnableResponseDTO(Boolean enabled, LocalDateTime enabledAt, List<String> recoveryCodes) {
        this.enabled = enabled;
        this.enabledAt = enabledAt;
        this.recoveryCodes = recoveryCodes;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public LocalDateTime getEnabledAt() {
        return enabledAt;
    }

    public void setEnabledAt(LocalDateTime enabledAt) {
        this.enabledAt = enabledAt;
    }

    public List<String> getRecoveryCodes() {
        return recoveryCodes;
    }

    public void setRecoveryCodes(List<String> recoveryCodes) {
        this.recoveryCodes = recoveryCodes;
    }
}
