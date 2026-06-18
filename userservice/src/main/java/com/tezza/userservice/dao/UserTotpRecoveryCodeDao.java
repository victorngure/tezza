package com.tezza.userservice.dao;

import com.tezza.userservice.model.UserTotpRecoveryCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserTotpRecoveryCodeDao extends JpaRepository<UserTotpRecoveryCode, Long> {
    void deleteByUser_Id(Long userId);
}
