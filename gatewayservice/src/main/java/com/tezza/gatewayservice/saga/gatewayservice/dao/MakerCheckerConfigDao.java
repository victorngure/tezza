package com.tezza.gatewayservice.saga.gatewayservice.dao;

import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MakerCheckerConfigDao extends JpaRepository<MakerCheckerConfig, Long>,
        JpaSpecificationExecutor<MakerCheckerConfig> {

    Optional<MakerCheckerConfig> findByOperationKey(String operationKey);

    Optional<MakerCheckerConfig> findFirstByOperationKeyAndStatus(String operationKey, String status);

    Boolean existsByOperationKey(String operationKey);
}
