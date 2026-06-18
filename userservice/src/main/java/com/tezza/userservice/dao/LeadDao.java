package com.tezza.userservice.dao;

import com.tezza.userservice.model.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface LeadDao extends JpaRepository<Lead, Long>, JpaSpecificationExecutor<Lead> {
}
