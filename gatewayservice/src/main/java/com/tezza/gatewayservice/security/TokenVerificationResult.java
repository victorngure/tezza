package com.tezza.gatewayservice.security;

public class TokenVerificationResult {
    private final boolean revoked;
    private final boolean tokenVersionValid;

    public TokenVerificationResult(boolean revoked, boolean tokenVersionValid) {
        this.revoked = revoked;
        this.tokenVersionValid = tokenVersionValid;
    }

    public boolean isRevoked() {
        return revoked;
    }

    public boolean isTokenVersionValid() {
        return tokenVersionValid;
    }
}
