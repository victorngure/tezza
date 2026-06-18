package com.mwananchigo.dispatcher.dao;

import com.mwananchigo.dispatcher.model.B2CResultRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface B2CResultRequestDao extends JpaRepository<B2CResultRequest, Long>,
        JpaSpecificationExecutor<B2CResultRequest> {
    Optional<B2CResultRequest> findTopByOriginatorConversationIdOrderByIdDesc(String originatorConversationId);
}
