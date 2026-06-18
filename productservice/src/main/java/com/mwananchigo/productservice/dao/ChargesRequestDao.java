package com.mwananchigo.productservice.dao;

import com.mwananchigo.productservice.model.ChargeRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ChargesRequestDao extends JpaRepository<ChargeRequest, Long>,
        JpaSpecificationExecutor<ChargeRequest> {
}
