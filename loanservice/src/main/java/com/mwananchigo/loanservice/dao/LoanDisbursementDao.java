package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.LoanDisbursement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanDisbursementDao extends JpaRepository<LoanDisbursement, Long>, JpaSpecificationExecutor<LoanDisbursement> {
}

