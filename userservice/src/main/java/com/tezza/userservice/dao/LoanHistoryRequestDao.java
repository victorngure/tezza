package com.tezza.userservice.dao;

import com.tezza.userservice.model.LoanHistoryRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface LoanHistoryRequestDao extends JpaRepository<LoanHistoryRequest, Long>,
        JpaSpecificationExecutor<LoanHistoryRequest> {
    Optional<LoanHistoryRequest> findTopByNationalIdOrderByCreatedAtDesc(String nationalId);
}
