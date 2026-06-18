package com.mwananchigo.dispatcher.dao;

import com.mwananchigo.dispatcher.model.B2CDisbursementRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface B2CDisbursementRequestDao extends JpaRepository<B2CDisbursementRequest, Long>,
        JpaSpecificationExecutor<B2CDisbursementRequest> {
}
