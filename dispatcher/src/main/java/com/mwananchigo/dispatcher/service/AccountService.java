package com.mwananchigo.dispatcher.service;

import com.mwananchigo.dispatcher.criteria.AccountCriteria;
import com.mwananchigo.dispatcher.dao.AccountDao;
import com.mwananchigo.dispatcher.dto.AccountDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.BalanceCallbackDTO;
import com.mwananchigo.dispatcher.mapper.AccountMapper;
import com.mwananchigo.dispatcher.model.Account;
import com.mwananchigo.dispatcher.model.AccountBalanceRequest;
import com.mwananchigo.dispatcher.specification.AccountSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
public class AccountService {
    private final Logger log = LoggerFactory.getLogger(AccountService.class);

    private final AccountDao accountDao;
    private final AccountMapper accountMapper;

    public AccountService(AccountDao accountDao, AccountMapper accountMapper) {
        this.accountDao = accountDao;
        this.accountMapper = accountMapper;
    }

    public AccountDTO save(AccountDTO accountDTO) {
        log.debug("Request to save Account : {}", accountDTO);
        Account account = accountMapper.toEntity(accountDTO);
        account = accountDao.save(account);
        log.info("Account saved with id: {}", account.getId());
        return accountMapper.toDto(account);
    }

    public AccountDTO update(Long id, AccountDTO accountDTO) {
        if (id == null) {
            throw new IllegalArgumentException("Account ID must not be null for update.");
        }
        if (!accountDao.existsById(id)) {
            throw new EntityNotFoundException("Account not found with id: " + id);
        }

        accountDTO.setId(id);
        Account account = accountMapper.toEntity(accountDTO);
        account = accountDao.save(account);
        log.info("Account updated with id: {}", account.getId());
        return accountMapper.toDto(account);
    }

    @Transactional(readOnly = true)
    public AccountDTO findOne(Long id) {
        log.debug("Request to get Account : {}", id);
        Account account = accountDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + id));
        return accountMapper.toDto(account);
    }

    @Transactional(readOnly = true)
    public Page<AccountDTO> findByCriteria(AccountCriteria criteria, Pageable pageable) {
        log.debug("Request to get Accounts by criteria: {}", criteria);
        Specification<Account> specification = AccountSpecification.byCriteria(criteria);
        return accountDao.findAll(specification, pageable).map(accountMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Request to delete Account : {}", id);
        if (!accountDao.existsById(id)) {
            throw new EntityNotFoundException("Account not found with id: " + id);
        }
        accountDao.deleteById(id);
        log.info("Account deleted: {}", id);
    }

    public AccountDTO findByAccountNumber(String accountNumber) {
        log.debug("Request to get Account by account number: {}", accountNumber);
        Account account = accountDao.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new EntityNotFoundException("Account not found with account number: " + accountNumber));
        return accountMapper.toDto(account);
    }

    public Boolean existsByAccountNumber(String accountNumber) {
        log.debug("Request to check if Account exists by account number: {}", accountNumber);
        return accountDao.existsByAccountNumber(accountNumber);
    }

    public void updateBalances(BalanceCallbackDTO balanceCallbackDTO, AccountBalanceRequest accountBalanceRequest) {
        log.info("Updating account balances for account number: {}", accountBalanceRequest.getAccountNumber());

        Account account = accountDao.findByAccountNumber(accountBalanceRequest.getAccountNumber())
                .orElseThrow(() -> new EntityNotFoundException("Account not found with account number: " + accountBalanceRequest.getAccountNumber()));

        account.setWorkingAccountAvailable(balanceCallbackDTO.getWorkingAccountAvailable());
        account.setUtilityAccountAvailable(balanceCallbackDTO.getUtilityAccountAvailable());
        account.setChargesPaidAccountAvailable(balanceCallbackDTO.getChargesPaidAccountAvailable());
        account.setMerchantAccountAvailable(balanceCallbackDTO.getMerchantAccountAvailable());

        update(account.getId(), accountMapper.toDto(account));
    }

    public void updateB2CAvailableFunds(BigDecimal workingAccountAvailable, BigDecimal utilityAccountAvailable) {
        log.info("Updating B2C account available funds");

        Account account = accountDao.findFirstByAccountType("B2C")
                .orElseThrow(() -> new EntityNotFoundException("B2C account not found."));

        if (workingAccountAvailable != null) {
            account.setWorkingAccountAvailable(workingAccountAvailable);
        }

        if (utilityAccountAvailable != null) {
            account.setUtilityAccountAvailable(utilityAccountAvailable);
        }

        update(account.getId(), accountMapper.toDto(account));
    }
}
