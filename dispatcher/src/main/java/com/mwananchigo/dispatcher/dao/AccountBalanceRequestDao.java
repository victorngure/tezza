package com.mwananchigo.dispatcher.dao;

import com.mwananchigo.dispatcher.model.AccountBalanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountBalanceRequestDao extends JpaRepository<AccountBalanceRequest, Long>,
        JpaSpecificationExecutor<AccountBalanceRequest> {
    Optional<AccountBalanceRequest> findByAccountNumberAndStatus(String accountNumber, String status);

    Optional<AccountBalanceRequest> findByOriginatorConversationIDAndStatus(String originatorConversationID, String status);

    Optional<AccountBalanceRequest> findByConversationIDAndStatus(String conversationID, String status);
}
