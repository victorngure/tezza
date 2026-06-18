package com.tezza.gatewayservice.saga.userservice.dto;

public class OTPDTO {
    private String code;
    private String status;
    private String phoneNumber;
    private String email;
    private String channel;
    private String context;
    private UserDTO user;

    public OTPDTO() {
    }

    public OTPDTO(String code, String status, String phoneNumber,
                  String email, String channel, UserDTO user,
                  String context) {
        this.code = code;
        this.status = status;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.channel = channel;
        this.user = user;
        this.context = context;
    }

    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getChannel() {
        return channel;
    }
    public void setChannel(String channel) {
        this.channel = channel;
    }

    public UserDTO getUser() {
        return user;
    }
    public void setUser(UserDTO user) {
        this.user = user;
    }

    public String getContext() { return context; }

    public void setContext(String context) { this.context = context; }

    @Override
    public String toString() {
        return "OTPDTO{" +
                "code='" + code + '\'' +
                ", status='" + status + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", channel='" + channel + '\'' +
                ", context='" + context + '\'' +
                ", user=" + user +
                '}';
    }
}