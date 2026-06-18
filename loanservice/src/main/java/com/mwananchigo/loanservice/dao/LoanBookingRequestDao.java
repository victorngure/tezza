package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.LoanBookingRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanBookingRequestDao extends JpaRepository<LoanBookingRequest, Long>, JpaSpecificationExecutor<LoanBookingRequest> {
    List<LoanBookingRequest> findByLoanApplicationReference(String loanApplicationReference);
}

