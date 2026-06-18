package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "leads")
public class Lead extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lead_seq")
    @SequenceGenerator(
            name = "lead_seq",
            sequenceName = "lead_sequence",
            allocationSize = 1
    )
    private Long id;

    private String fullNames;

    private String nationalId;

    private String email;

    private String phoneNumber;

    private String status;

    public Lead() {
        // Default constructor for JPA
    }

    public Lead(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                Long id, String nationalId, String email, String phoneNumber, String status, String fullNames) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.nationalId = nationalId;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.fullNames = fullNames;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFullNames() {
        return fullNames;
    }

    public void setFullNames(String fullNames) {
        this.fullNames = fullNames;
    }
}
