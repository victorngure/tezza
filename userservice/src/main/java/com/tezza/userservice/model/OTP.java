package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "otp")
public class OTP extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "otp_seq")
    @SequenceGenerator(
            name = "otp_seq",
            sequenceName = "otp_sequence",
            allocationSize = 1
    )
    private Long id;

    @NotNull
    @Column(nullable = false)
    private String code;

    @NotNull
    @Column(nullable = false)
    private String status;

    private String phoneNumber;

    private String email;

    @NotNull
    @Column(nullable = false)
    private String channel;

    private String context;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    public OTP() {
        // Default constructor for JPA
    }

    public OTP(Long id, String code, String status,
               String phoneNumber, String email,
               String channel, User user, String context) {
        this.id = id;
        this.code = code;
        this.status = status;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.channel = channel;
        this.user = user;
        this.context = context;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public @NotNull String getCode() {
        return code;
    }
    public void setCode(@NotNull String code) {
        this.code = code;
    }

    public @NotNull String getStatus() {
        return status;
    }
    public void setStatus(@NotNull String status) {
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

    public @NotNull String getChannel() {
        return channel;
    }
    public void setChannel(@NotNull String channel) {
        this.channel = channel;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }
}
