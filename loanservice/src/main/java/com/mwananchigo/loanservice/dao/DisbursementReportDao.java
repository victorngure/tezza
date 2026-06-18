package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.views.DisbursementReportView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface DisbursementReportDao extends JpaRepository<DisbursementReportView, Long>, JpaSpecificationExecutor<DisbursementReportView> {
}
