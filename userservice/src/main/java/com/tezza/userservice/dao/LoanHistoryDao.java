package com.tezza.userservice.dao;

import com.tezza.userservice.model.LoanHistory;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface LoanHistoryDao extends JpaRepository<LoanHistory, Long>,
        JpaSpecificationExecutor<LoanHistory> {
    @Modifying
    @Transactional
    @Query("UPDATE LoanHistory l SET l.status = 'INACTIVE' WHERE l.user.id = :userId")
    int deactivateByUserId(@Param("userId") Long userId);

    Optional<LoanHistory> findFirstByUserIdAndStatus(Long userId, String status);
}
