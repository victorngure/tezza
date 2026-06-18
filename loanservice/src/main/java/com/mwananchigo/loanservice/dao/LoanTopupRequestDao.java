package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.LoanTopupRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanTopupRequestDao extends JpaRepository<LoanTopupRequest, Long>, JpaSpecificationExecutor<LoanTopupRequest> {
    List<LoanTopupRequest> findByLoanApplicationReference(String loanReference);
}

