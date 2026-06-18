package com.tezza.gatewayservice.saga.userservice.dto;

public class TokenIntrospectionRequestDTO {
    private String token;

    public TokenIntrospectionRequestDTO() {
    }

    public TokenIntrospectionRequestDTO(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
