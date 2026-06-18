package com.mwananchigo.dispatcher.dao;

import com.mwananchigo.dispatcher.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountDao extends JpaRepository<Account, Long>, JpaSpecificationExecutor<Account> {
    Optional<Account> findByAccountNumber(String accountNumber);

    Optional<Account> findFirstByAccountType(String accountType);

    boolean existsByAccountNumber(String accountNumber);
}
