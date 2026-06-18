package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.LoanRepayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoanRepaymentDao extends JpaRepository<LoanRepayment, Long>,
        JpaSpecificationExecutor<LoanRepayment> {
    Optional<LoanRepayment> findByRepaymentReference(String repaymentReference);

    long countByLoanReference(String loanReference);
}

