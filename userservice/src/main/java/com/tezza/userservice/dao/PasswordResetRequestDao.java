package com.tezza.userservice.dao;

import com.tezza.userservice.model.PasswordResetRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PasswordResetRequestDao extends JpaRepository<PasswordResetRequest, Long>,
        JpaSpecificationExecutor<PasswordResetRequest> {
    Optional<PasswordResetRequest> findTopByUserIdOrderByCreatedAtDesc(Long userId);
}
