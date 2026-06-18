package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.views.QualifiedTopupReportView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface QualifiedTopupReportDao extends JpaRepository<QualifiedTopupReportView, Long>, JpaSpecificationExecutor<QualifiedTopupReportView> {
}
