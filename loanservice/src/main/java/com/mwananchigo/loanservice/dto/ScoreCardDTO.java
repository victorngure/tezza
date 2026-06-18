package com.mwananchigo.loanservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mwananchigo.loanservice.shared.generic.GenericDTO;
import lombok.Builder;
import lombok.ToString;

import java.math.BigDecimal;

@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ScoreCardDTO extends GenericDTO {
    private Long id;

    private Long scoringId;

    private Long comprehensiveScoringId;

    private String crbGrade;

    private BigDecimal totalScore;

    private BigDecimal limitAmount;

    private String limitCalculationStatus;

    private String limitCalculationMessage;

    private String status;

    private String response;

    public ScoreCardDTO() {
        //
    }

    public ScoreCardDTO(Long id, Long scoringId, Long comprehensiveScoringId, String crbGrade,
                        BigDecimal totalScore, BigDecimal limitAmount, String limitCalculationStatus,
                        String limitCalculationMessage, String status, String response) {
        this.id = id;
        this.scoringId = scoringId;
        this.comprehensiveScoringId = comprehensiveScoringId;
        this.crbGrade = crbGrade;
        this.totalScore = totalScore;
        this.limitAmount = limitAmount;
        this.limitCalculationStatus = limitCalculationStatus;
        this.limitCalculationMessage = limitCalculationMessage;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getScoringId() {
        return scoringId;
    }

    public void setScoringId(Long scoringId) {
        this.scoringId = scoringId;
    }

    public Long getComprehensiveScoringId() {
        return comprehensiveScoringId;
    }

    public void setComprehensiveScoringId(Long comprehensiveScoringId) {
        this.comprehensiveScoringId = comprehensiveScoringId;
    }

    public String getCrbGrade() {
        return crbGrade;
    }

    public void setCrbGrade(String crbGrade) {
        this.crbGrade = crbGrade;
    }

    public BigDecimal getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(BigDecimal totalScore) {
        this.totalScore = totalScore;
    }

    public BigDecimal getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(BigDecimal limitAmount) {
        this.limitAmount = limitAmount;
    }

    public String getLimitCalculationStatus() {
        return limitCalculationStatus;
    }

    public void setLimitCalculationStatus(String limitCalculationStatus) {
        this.limitCalculationStatus = limitCalculationStatus;
    }

    public String getLimitCalculationMessage() {
        return limitCalculationMessage;
    }

    public void setLimitCalculationMessage(String limitCalculationMessage) {
        this.limitCalculationMessage = limitCalculationMessage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}
