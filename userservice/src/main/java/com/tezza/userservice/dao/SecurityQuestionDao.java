package com.tezza.userservice.dao;

import com.tezza.userservice.model.SecurityQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SecurityQuestionDao extends JpaRepository<SecurityQuestion, Long>,
        JpaSpecificationExecutor<SecurityQuestion> {
    List<SecurityQuestion> findTop5ByStatusIgnoreCaseAndUserTypeIgnoreCaseOrderByIdAsc(String status, String userType);
}
