package com.tezza.userservice.dao;

import com.tezza.userservice.model.RevokedToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;

public interface RevokedTokenDao extends JpaRepository<RevokedToken, Long> {
    boolean existsByJti(String jti);
    void deleteByExpiresAtBefore(Date now);
}
