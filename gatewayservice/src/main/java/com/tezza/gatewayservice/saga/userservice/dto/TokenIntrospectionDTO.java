package com.tezza.gatewayservice.saga.userservice.dto;

public class TokenIntrospectionDTO {
    private Boolean revoked;
    private Integer currentTokenVersion;

    public TokenIntrospectionDTO() {
    }

    public TokenIntrospectionDTO(Boolean revoked, Integer currentTokenVersion) {
        this.revoked = revoked;
        this.currentTokenVersion = currentTokenVersion;
    }

    public Boolean getRevoked() {
        return revoked;
    }

    public void setRevoked(Boolean revoked) {
        this.revoked = revoked;
    }

    public Integer getCurrentTokenVersion() {
        return currentTokenVersion;
    }

    public void setCurrentTokenVersion(Integer currentTokenVersion) {
        this.currentTokenVersion = currentTokenVersion;
    }
}
