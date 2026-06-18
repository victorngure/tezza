package com.tezza.gatewayservice.saga.gatewayservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class DeviceCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private InstantFilter firstSeen;
    private InstantFilter lastSeen;
    private StringFilter lastIpAddress;
    private StringFilter fcmToken;
    private StringFilter deviceId;
    private StringFilter operatingSystem;
    private StringFilter platform;
    private StringFilter appVersion;
    private IntegerFilter buildNumber;
    private StringFilter clientId;
    private StringFilter clientTokenHash;
    private InstantFilter clientTokenIssuedAt;
    private StringFilter deviceOwner;
    private StringFilter status;
    private Boolean distinct;

    public DeviceCriteria() {
        //
    }

    public DeviceCriteria(DeviceCriteria other) {
        super(other);
        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.firstSeen = other.firstSeen == null ? null : other.firstSeen.copy();
        this.lastSeen = other.lastSeen == null ? null : other.lastSeen.copy();
        this.lastIpAddress = other.lastIpAddress == null ? null : other.lastIpAddress.copy();
        this.fcmToken = other.fcmToken == null ? null : other.fcmToken.copy();
        this.deviceId = other.deviceId == null ? null : other.deviceId.copy();
        this.operatingSystem = other.operatingSystem == null ? null : other.operatingSystem.copy();
        this.platform = other.platform == null ? null : other.platform.copy();
        this.appVersion = other.appVersion == null ? null : other.appVersion.copy();
        this.buildNumber = other.buildNumber == null ? null : other.buildNumber.copy();
        this.clientId = other.clientId == null ? null : other.clientId.copy();
        this.clientTokenHash = other.clientTokenHash == null ? null : other.clientTokenHash.copy();
        this.clientTokenIssuedAt = other.clientTokenIssuedAt == null ? null : other.clientTokenIssuedAt.copy();
        this.deviceOwner = other.deviceOwner == null ? null : other.deviceOwner.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    @Override
    public DeviceCriteria copy() {
        return new DeviceCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public InstantFilter getFirstSeen() {
        return firstSeen;
    }

    public void setFirstSeen(InstantFilter firstSeen) {
        this.firstSeen = firstSeen;
    }

    public InstantFilter getLastSeen() {
        return lastSeen;
    }

    public void setLastSeen(InstantFilter lastSeen) {
        this.lastSeen = lastSeen;
    }

    public StringFilter getLastIpAddress() {
        return lastIpAddress;
    }

    public void setLastIpAddress(StringFilter lastIpAddress) {
        this.lastIpAddress = lastIpAddress;
    }

    public StringFilter getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(StringFilter fcmToken) {
        this.fcmToken = fcmToken;
    }

    public StringFilter getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(StringFilter deviceId) {
        this.deviceId = deviceId;
    }

    public StringFilter getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(StringFilter operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public StringFilter getPlatform() {
        return platform;
    }

    public void setPlatform(StringFilter platform) {
        this.platform = platform;
    }

    public StringFilter getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(StringFilter appVersion) {
        this.appVersion = appVersion;
    }

    public IntegerFilter getBuildNumber() {
        return buildNumber;
    }

    public void setBuildNumber(IntegerFilter buildNumber) {
        this.buildNumber = buildNumber;
    }

    public StringFilter getClientId() {
        return clientId;
    }

    public void setClientId(StringFilter clientId) {
        this.clientId = clientId;
    }

    public StringFilter getClientTokenHash() {
        return clientTokenHash;
    }

    public void setClientTokenHash(StringFilter clientTokenHash) {
        this.clientTokenHash = clientTokenHash;
    }

    public InstantFilter getClientTokenIssuedAt() {
        return clientTokenIssuedAt;
    }

    public void setClientTokenIssuedAt(InstantFilter clientTokenIssuedAt) {
        this.clientTokenIssuedAt = clientTokenIssuedAt;
    }

    public StringFilter getDeviceOwner() {
        return deviceOwner;
    }

    public void setDeviceOwner(StringFilter deviceOwner) {
        this.deviceOwner = deviceOwner;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
