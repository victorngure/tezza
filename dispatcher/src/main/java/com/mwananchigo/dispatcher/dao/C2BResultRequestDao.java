package com.mwananchigo.dispatcher.dao;

import com.mwananchigo.dispatcher.model.C2BResultRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface C2BResultRequestDao extends JpaRepository<C2BResultRequest, Long>,
        JpaSpecificationExecutor<C2BResultRequest> {
    Optional<C2BResultRequest> findByRefNumber(String referenceNumber);
}
