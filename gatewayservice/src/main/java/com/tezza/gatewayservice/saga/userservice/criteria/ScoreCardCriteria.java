package com.tezza.gatewayservice.saga.userservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class ScoreCardCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter scoringId;
    private LongFilter comprehensiveScoringId;
    private LongFilter userId;
    private StringFilter crbGrade;
    private BigDecimalFilter totalScore;
    private BigDecimalFilter limitAmount;
    private StringFilter limitCalculationStatus;
    private StringFilter limitCalculationMessage;
    private StringFilter status;
    private Boolean distinct;

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }

    public LongFilter getScoringId() { return scoringId; }
    public void setScoringId(LongFilter scoringId) { this.scoringId = scoringId; }

    public LongFilter getComprehensiveScoringId() { return comprehensiveScoringId; }
    public void setComprehensiveScoringId(LongFilter comprehensiveScoringId) { this.comprehensiveScoringId = comprehensiveScoringId; }

    public LongFilter getUserId() { return userId; }
    public void setUserId(LongFilter userId) { this.userId = userId; }

    public StringFilter getCrbGrade() { return crbGrade; }
    public void setCrbGrade(StringFilter crbGrade) { this.crbGrade = crbGrade; }

    public BigDecimalFilter getTotalScore() { return totalScore; }
    public void setTotalScore(BigDecimalFilter totalScore) { this.totalScore = totalScore; }

    public BigDecimalFilter getLimitAmount() { return limitAmount; }
    public void setLimitAmount(BigDecimalFilter limitAmount) { this.limitAmount = limitAmount; }

    public StringFilter getLimitCalculationStatus() { return limitCalculationStatus; }
    public void setLimitCalculationStatus(StringFilter limitCalculationStatus) { this.limitCalculationStatus = limitCalculationStatus; }

    public StringFilter getLimitCalculationMessage() { return limitCalculationMessage; }
    public void setLimitCalculationMessage(StringFilter limitCalculationMessage) { this.limitCalculationMessage = limitCalculationMessage; }

    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }

    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    public ScoreCardCriteria() {}

    public ScoreCardCriteria(ScoreCardCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.scoringId = other.scoringId == null ? null : other.scoringId.copy();
        this.comprehensiveScoringId = other.comprehensiveScoringId == null ? null : other.comprehensiveScoringId.copy();
        this.userId = other.userId == null ? null : other.userId.copy();
        this.crbGrade = other.crbGrade == null ? null : other.crbGrade.copy();
        this.totalScore = other.totalScore == null ? null : other.totalScore.copy();
        this.limitAmount = other.limitAmount == null ? null : other.limitAmount.copy();
        this.limitCalculationStatus = other.limitCalculationStatus == null ? null : other.limitCalculationStatus.copy();
        this.limitCalculationMessage = other.limitCalculationMessage == null ? null : other.limitCalculationMessage.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ScoreCardCriteria copy() {
        return new ScoreCardCriteria(this);
    }
}