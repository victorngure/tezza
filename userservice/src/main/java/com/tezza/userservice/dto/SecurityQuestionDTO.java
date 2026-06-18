package com.tezza.userservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.userservice.shared.generic.GenericDTO;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecurityQuestionDTO extends GenericDTO {
    private Long id;
    private String question;
    private String userType;
    private String status;

    public SecurityQuestionDTO() {
    }

    public SecurityQuestionDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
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

    @Override
    public String toString() {
        return "SecurityQuestionDTO{" +
                "id=" + id +
                ", question='" + question + '\'' +
                ", userType='" + userType + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
