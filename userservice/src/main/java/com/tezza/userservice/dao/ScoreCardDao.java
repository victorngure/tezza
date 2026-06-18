package com.tezza.userservice.dao;

import com.tezza.userservice.model.ScoreCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ScoreCardDao extends JpaRepository<ScoreCard, Long>,
        JpaSpecificationExecutor<ScoreCard>, LatestIdDao<ScoreCard, Long> {
    @Override
    @Query("SELECT COALESCE(MAX(s.id), 0) FROM OTP s")
    Long findLatestId();

    Optional<ScoreCard> findByUserId(Long id);

    Optional<ScoreCard> findTopByUserNationalIdOrderByCreatedAtDesc(String nationalId);
}
