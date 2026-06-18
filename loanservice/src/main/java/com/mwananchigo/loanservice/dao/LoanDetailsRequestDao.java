package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.dto.LoanDetailsRequestDTO;
import com.mwananchigo.loanservice.model.LoanDetailsRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanDetailsRequestDao extends JpaRepository<LoanDetailsRequest, Long>, JpaSpecificationExecutor<LoanDetailsRequest> {
    List<LoanDetailsRequest> findTopByLoanApplicationReferenceOrderByIdDesc(String loanApplicationReference);
}

