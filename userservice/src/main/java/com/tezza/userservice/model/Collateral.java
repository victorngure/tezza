package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "collaterals")
public class Collateral extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "collateral_seq")
    @SequenceGenerator(
            name = "collateral_seq",
            sequenceName = "collateral_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    private String collateralNumber;

    private String collateralType;

    private String status;

    private String location;

    private Boolean isDefault;

    public Collateral() {
    }

    public Collateral(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                      Long id, User user, String collateralNumber, String collateralType, String status, String location, Boolean isDefault) {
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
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
}
