package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.views.LoanRegisterView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRegisterDao extends JpaRepository<LoanRegisterView, Long>, JpaSpecificationExecutor<LoanRegisterView> {
}
