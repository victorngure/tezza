package com.tezza.userservice.dao;

import com.tezza.userservice.model.AccessRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccessRuleDao extends JpaRepository<AccessRule, Long>, JpaSpecificationExecutor<AccessRule> {
    List<AccessRule> findAllByRoleId(Long roleId);

    boolean existsByRoleIdAndModule(Long id, String module);
}

