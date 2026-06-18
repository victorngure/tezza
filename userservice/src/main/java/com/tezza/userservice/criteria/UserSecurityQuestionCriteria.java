package com.tezza.userservice.criteria;

import com.tezza.userservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class UserSecurityQuestionCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter userId;
    private LongFilter securityQuestionId;
    private StringFilter answerHash;
    private StringFilter status;
    private Boolean distinct;

    public UserSecurityQuestionCriteria() {
    }

    public UserSecurityQuestionCriteria(UserSecurityQuestionCriteria other) {
        super(other);

        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.userId = other.userId == null ? null : other.userId.copy();
        this.securityQuestionId = other.securityQuestionId == null ? null : other.securityQuestionId.copy();
        this.answerHash = other.answerHash == null ? null : other.answerHash.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public LongFilter getUserId() {
        return userId;
    }

    public void setUserId(LongFilter userId) {
        this.userId = userId;
    }

    public LongFilter getSecurityQuestionId() {
        return securityQuestionId;
    }

    public void setSecurityQuestionId(LongFilter securityQuestionId) {
        this.securityQuestionId = securityQuestionId;
    }

    public StringFilter getAnswerHash() {
        return answerHash;
    }

    public void setAnswerHash(StringFilter answerHash) {
        this.answerHash = answerHash;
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

    @Override
    public UserSecurityQuestionCriteria copy() {
        return new UserSecurityQuestionCriteria(this);
    }
}
