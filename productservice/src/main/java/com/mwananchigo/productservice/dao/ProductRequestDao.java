package com.mwananchigo.productservice.dao;

import com.mwananchigo.productservice.model.ProductRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRequestDao extends JpaRepository<ProductRequest, Long>,
        JpaSpecificationExecutor<ProductRequest> {
}
