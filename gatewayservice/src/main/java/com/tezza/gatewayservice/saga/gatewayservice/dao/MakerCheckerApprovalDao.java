package com.tezza.gatewayservice.saga.gatewayservice.dao;

import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerApproval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MakerCheckerApprovalDao extends JpaRepository<MakerCheckerApproval, Long>,
        JpaSpecificationExecutor<MakerCheckerApproval> {

    boolean existsByMakerCheckerRequest_IdAndLevelAndApproverUsername(Long makerCheckerRequestId, Integer level, String approverUsername);

    boolean existsByMakerCheckerRequest_IdAndApproverUsername(Long makerCheckerRequestId, String approverUsername);

    List<MakerCheckerApproval> findAllByMakerCheckerRequest_IdOrderByLevelAscIdAsc(Long makerCheckerRequestId);
}
