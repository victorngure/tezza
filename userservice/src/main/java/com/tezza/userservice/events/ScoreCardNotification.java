package com.tezza.userservice.events;

import java.math.BigDecimal;

public class ScoreCardNotification {
    private final Long userId;
    private final BigDecimal limitAmount;

    public ScoreCardNotification(Long userId, BigDecimal limitAmount) {
        this.userId = userId;
        this.limitAmount = limitAmount;
    }

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getLimitAmount() {
        return limitAmount;
    }
}
