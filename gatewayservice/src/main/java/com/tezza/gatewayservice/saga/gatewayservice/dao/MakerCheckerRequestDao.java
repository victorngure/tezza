package com.tezza.gatewayservice.saga.gatewayservice.dao;

import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface MakerCheckerRequestDao extends JpaRepository<MakerCheckerRequest, Long>,
        JpaSpecificationExecutor<MakerCheckerRequest> {

    Optional<MakerCheckerRequest> findByRequestHash(String requestHash);

    Optional<MakerCheckerRequest> findByRequestHashAndStatus(String requestHash, String status);

    boolean existsByOperationKeyAndTargetServiceAndCreatedByAndStatusIn(
            String operationKey,
            String targetService,
            String createdBy,
            Collection<String> statuses
    );

    List<MakerCheckerRequest> findByOperationKeyAndTargetServiceAndCreatedByAndStatusInOrderByCreatedAtDesc(
            String operationKey,
            String targetService,
            String createdBy,
            Collection<String> statuses
    );
}
