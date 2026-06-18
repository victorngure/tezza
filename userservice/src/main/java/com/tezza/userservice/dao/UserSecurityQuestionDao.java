package com.tezza.userservice.dao;

import com.tezza.userservice.model.UserSecurityQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserSecurityQuestionDao extends JpaRepository<UserSecurityQuestion, Long>,
        JpaSpecificationExecutor<UserSecurityQuestion> {
    boolean existsByUserIdAndSecurityQuestionId(Long userId, Long securityQuestionId);
    boolean existsByUserIdAndStatus(Long userId, String status);
    List<UserSecurityQuestion> findByUserIdAndStatus(Long userId, String status);
}
