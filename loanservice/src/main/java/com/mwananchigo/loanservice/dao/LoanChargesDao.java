package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.LoanCharges;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanChargesDao extends JpaRepository<LoanCharges, Long>,
        JpaSpecificationExecutor<LoanCharges> {
}
