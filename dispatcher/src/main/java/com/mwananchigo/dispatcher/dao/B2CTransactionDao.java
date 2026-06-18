package com.mwananchigo.dispatcher.dao;

import com.mwananchigo.dispatcher.model.B2CTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface B2CTransactionDao extends JpaRepository<B2CTransaction, Long>,
        JpaSpecificationExecutor<B2CTransaction> {
    Optional<B2CTransaction> findByConversationIdAndStatus(String originatorConversationId, String status);

    boolean existsByBusinessReferenceNumberAndStatus(String businessReferenceNumber, String status);

    boolean existsByBusinessReferenceNumberAndStatusNotIn(String businessReferenceNumber, String... statuses);

    Optional<B2CTransaction> findByBusinessReferenceNumber(String businessReferenceNumber);

    Optional<B2CTransaction> findByOriginatorConversationId(String originatorConversationId);

    Optional<B2CTransaction> findTopByBusinessReferenceNumberOrderByIdDesc(String businessReferenceNumber);

    Optional<B2CTransaction> findTopByBusinessReferenceNumberAndStatusOrderByIdDesc(String businessReferenceNumber, String status);
}
