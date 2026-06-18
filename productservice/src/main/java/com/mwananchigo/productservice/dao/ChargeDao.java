package com.mwananchigo.productservice.dao;

import com.mwananchigo.productservice.model.Charge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChargeDao extends JpaRepository<Charge, Long>,
        JpaSpecificationExecutor<Charge> {
    boolean existsByProductProductCode(String code);
    boolean existsByCode(String chargeCode);
    Optional<Charge> findByCode(String code);

    List<Charge> findByProductProductCode(String productCode);

    void deleteAllByProductProductCode(String productCode);
}
