package com.tezza.userservice.dao;

import com.tezza.userservice.model.CollateralRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CollateralRequestDao extends JpaRepository<CollateralRequest, Long>,
        JpaSpecificationExecutor<CollateralRequest> {
    Optional<CollateralRequest> findTopByNationalIdOrderByCreatedAtDesc(String nationalId);
}
