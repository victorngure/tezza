package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.views.CollectionReportView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CollectionReportDao extends JpaRepository<CollectionReportView, Long>, JpaSpecificationExecutor<CollectionReportView> {
}
