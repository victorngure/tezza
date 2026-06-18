package com.tezza.userservice.dao;

import com.tezza.userservice.model.views.CustomerReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerReportDao extends JpaRepository<CustomerReport, Long>, JpaSpecificationExecutor<CustomerReport> {
}
