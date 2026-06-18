package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "security_questions")
public class SecurityQuestion extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "security_question_seq")
    @SequenceGenerator(
            name = "security_question_seq",
            sequenceName = "security_question_sequence",
            allocationSize = 1
    )
    private Long id;

    @Column(nullable = false)
    private String question;

    @Column(nullable = false)
    private String userType;

    @Column(nullable = false)
    private String status;

    public SecurityQuestion() {
        // Default constructor for JPA
    }

    public SecurityQuestion(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                            Long id, String question, String userType, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.question = question;
        this.userType = userType;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
