package com.tezza.userservice.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "user_totp_recovery_codes")
public class UserTotpRecoveryCode {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_totp_recovery_codes_seq")
    @SequenceGenerator(
            name = "user_totp_recovery_codes_seq",
            sequenceName = "user_totp_recovery_codes_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    private String codeHash;

    private Boolean used = false;

    private Date usedAt;

    public UserTotpRecoveryCode() {
    }

    public UserTotpRecoveryCode(Long id, User user, String codeHash, Boolean used, Date usedAt) {
        this.id = id;
        this.user = user;
        this.codeHash = codeHash;
        this.used = used;
        this.usedAt = usedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getCodeHash() {
        return codeHash;
    }

    public void setCodeHash(String codeHash) {
        this.codeHash = codeHash;
    }

    public Boolean getUsed() {
        return used;
    }

    public void setUsed(Boolean used) {
        this.used = used;
    }

    public Date getUsedAt() {
        return usedAt;
    }

    public void setUsedAt(Date usedAt) {
        this.usedAt = usedAt;
    }
}
