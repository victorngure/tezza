package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.RepaymentScheduleRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepaymentScheduleRequestDao extends JpaRepository<RepaymentScheduleRequest, Long>, JpaSpecificationExecutor<RepaymentScheduleRequest> {
    List<RepaymentScheduleRequest> findByLoanApplicationReference(String loanApplicationReference);
}

