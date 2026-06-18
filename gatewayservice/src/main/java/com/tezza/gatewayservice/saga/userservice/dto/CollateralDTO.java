package com.tezza.gatewayservice.saga.userservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CollateralDTO extends GenericDTO {
    private Long id;

    private UserDTO user;

    private String collateralNumber;

    private String collateralType;

    private String status;

    private String location;

    private Boolean isDefault;

    public CollateralDTO() {
    }

    public CollateralDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                         Long id, UserDTO user, String collateralNumber, String collateralType, String status, String location, Boolean isDefault) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.user = user;
        this.collateralNumber = collateralNumber;
        this.collateralType = collateralType;
        this.status = status;
        this.location = location;
        this.isDefault = isDefault;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public String getCollateralNumber() {
        return collateralNumber;
    }

    public void setCollateralNumber(String collateralNumber) {
        this.collateralNumber = collateralNumber;
    }

    public String getCollateralType() {
        return collateralType;
    }

    public void setCollateralType(String collateralType) {
        this.collateralType = collateralType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Boolean getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }

    @Override
    public String toString() {
        return "CollateralDTO{" +
                "id=" + id +
                ", user=" + user +
                ", collateralNumber='" + collateralNumber + '\'' +
                ", collateralType='" + collateralType + '\'' +
                ", status='" + status + '\'' +
                ", location='" + location + '\'' +
                ", isDefault=" + isDefault +
                '}';
    }
}
