package com.tezza.userservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.userservice.shared.generic.GenericDTO;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserSecurityQuestionDTO extends GenericDTO {
    private Long id;
    private UserDTO user;
    private SecurityQuestionDTO securityQuestion;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String answer;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String answerHash;
    private String status;

    public UserSecurityQuestionDTO() {
    }

    public UserSecurityQuestionDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                   Long id, UserDTO user, SecurityQuestionDTO securityQuestion, String answerHash, String status) {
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

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public SecurityQuestionDTO getSecurityQuestion() {
        return securityQuestion;
    }

    public void setSecurityQuestion(SecurityQuestionDTO securityQuestion) {
        this.securityQuestion = securityQuestion;
    }

    public String getAnswerHash() {
        return answerHash;
    }

    public void setAnswerHash(String answerHash) {
        this.answerHash = answerHash;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
