package com.tezza.gatewayservice.saga.ussdservice.dao;

import com.tezza.gatewayservice.saga.ussdservice.model.UssdSession;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface UssdSessionDao extends JpaRepository<UssdSession, Long>,
        JpaSpecificationExecutor<UssdSession> {

    Optional<UssdSession> findBySessionId(String sessionId);

    // Pessimistic lock lookup used to prevent race conditions when marking a session
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM UssdSession s WHERE s.sessionId = :sessionId AND s.msisdn = :msisdn")
    Optional<UssdSession> findBySessionIdAndMsisdnForUpdate(@Param("sessionId") String sessionId, @Param("msisdn") String msisdn);

    boolean existsByMsisdnAndModifiedAtAfter(
            String msisdn,
            LocalDateTime cutoffTime
    );
}