package com.tezza.gatewayservice.saga.gatewayservice.model;

import com.tezza.gatewayservice.shared.generic.GenericModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.Date;

@Entity
@Table(name = "device")
public class Device extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "device_seq")
    @SequenceGenerator(
            name = "device_seq",
            sequenceName = "device_sequence",
            allocationSize = 1
    )
    private Long id;
    private Instant firstSeen;
    private Instant lastSeen;
    private String lastIpAddress;
    private String fcmToken;
    @Column(unique = true, nullable = false)
    private String deviceId;
    private String operatingSystem;
    private String platform;
    private String appVersion;
    private Integer buildNumber;
    @Column(unique = true)
    private String clientId;
    private String clientTokenHash;
    private Instant clientTokenIssuedAt;
    private String deviceOwner;
    private String status;

    public Device() {
        //
    }

    public Device(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy, Long id, Instant firstSeen,
                  Instant lastSeen, String lastIpAddress, String fcmToken, String deviceId, String operatingSystem,
                  String platform, String appVersion, Integer buildNumber, String clientId, String clientTokenHash,
                  Instant clientTokenIssuedAt, String deviceOwner, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.firstSeen = firstSeen;
        this.lastSeen = lastSeen;
        this.lastIpAddress = lastIpAddress;
        this.fcmToken = fcmToken;
        this.deviceId = deviceId;
        this.operatingSystem = operatingSystem;
        this.platform = platform;
        this.appVersion = appVersion;
        this.buildNumber = buildNumber;
        this.clientId = clientId;
        this.clientTokenHash = clientTokenHash;
        this.clientTokenIssuedAt = clientTokenIssuedAt;
        this.deviceOwner = deviceOwner;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFirstSeen() {
        return firstSeen;
    }

    public void setFirstSeen(Instant firstSeen) {
        this.firstSeen = firstSeen;
    }

    public Instant getLastSeen() {
        return lastSeen;
    }

    public void setLastSeen(Instant lastSeen) {
        this.lastSeen = lastSeen;
    }

    public String getLastIpAddress() {
        return lastIpAddress;
    }

    public void setLastIpAddress(String lastIpAddress) {
        this.lastIpAddress = lastIpAddress;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public Integer getBuildNumber() {
        return buildNumber;
    }

    public void setBuildNumber(Integer buildNumber) {
        this.buildNumber = buildNumber;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientTokenHash() {
        return clientTokenHash;
    }

    public void setClientTokenHash(String clientTokenHash) {
        this.clientTokenHash = clientTokenHash;
    }

    public Instant getClientTokenIssuedAt() {
        return clientTokenIssuedAt;
    }

    public void setClientTokenIssuedAt(Instant clientTokenIssuedAt) {
        this.clientTokenIssuedAt = clientTokenIssuedAt;
    }

    public String getDeviceOwner() {
        return deviceOwner;
    }

    public void setDeviceOwner(String deviceOwner) {
        this.deviceOwner = deviceOwner;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
