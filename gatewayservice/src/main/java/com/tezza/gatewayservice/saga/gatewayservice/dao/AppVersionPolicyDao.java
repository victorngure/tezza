package com.tezza.gatewayservice.saga.gatewayservice.dao;

import com.tezza.gatewayservice.saga.gatewayservice.model.AppVersionPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppVersionPolicyDao extends JpaRepository<AppVersionPolicy, Long>,
        JpaSpecificationExecutor<AppVersionPolicy> {

    boolean existsByPlatform(String platform);

    Optional<AppVersionPolicy> findFirstByPlatformIgnoreCaseAndStatus(String platform, String status);
}
