package com.tezza.userservice.model;

import com.tezza.userservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "user_security_questions")
public class UserSecurityQuestion extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_security_question_seq")
    @SequenceGenerator(
            name = "user_security_question_seq",
            sequenceName = "user_security_question_sequence",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "security_question_id", nullable = false)
    private SecurityQuestion securityQuestion;

    @Column(nullable = false)
    private String answerHash;

    @Column(nullable = false)
    private String status;

    public UserSecurityQuestion() {
        // Default constructor for JPA
    }

    public UserSecurityQuestion(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                Long id, User user, SecurityQuestion securityQuestion, String answerHash, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.user = user;
        this.securityQuestion = securityQuestion;
        this.answerHash = answerHash;
        this.status = status;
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

    public SecurityQuestion getSecurityQuestion() {
        return securityQuestion;
    }

    public void setSecurityQuestion(SecurityQuestion securityQuestion) {
        this.securityQuestion = securityQuestion;
    }

    public String getAnswerHash() {
        return answerHash;
    }

    public void setAnswerHash(String answerHash) {
        this.answerHash = answerHash;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
