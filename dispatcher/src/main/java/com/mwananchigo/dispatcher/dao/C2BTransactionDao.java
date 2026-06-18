package com.mwananchigo.dispatcher.dao;

import com.mwananchigo.dispatcher.model.C2BTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface C2BTransactionDao extends JpaRepository<C2BTransaction, Long>,
        JpaSpecificationExecutor<C2BTransaction> {
    Optional<C2BTransaction> findByCheckoutRequestIDAndStatus(String checkoutRequestId, String status);

    Optional<C2BTransaction> findByTransactionReference(String refNumber);

    boolean existsByTransactionId(String transactionId);

    Optional<C2BTransaction> findByTransactionReferenceAndStatus(String refNumber, String status);

    Optional<C2BTransaction> findFirstByNationalIdAndAmountAndStatus(String nationalId, BigDecimal amountPaid, String status);

    long countByBusinessReferenceNumber(String loanReference);
}
