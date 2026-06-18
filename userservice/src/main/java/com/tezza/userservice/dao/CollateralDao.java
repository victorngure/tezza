package com.tezza.userservice.dao;

import com.tezza.userservice.model.Collateral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface CollateralDao extends JpaRepository<Collateral, Long>,
        JpaSpecificationExecutor<Collateral> {
    Boolean existsByCollateralNumber(String collateralNumber);

    Optional<Collateral> findByCollateralNumber(String collateralNumber);

    List<Collateral> findByUserId(Long userId);

    void deleteByUserId(Long userId);
}
