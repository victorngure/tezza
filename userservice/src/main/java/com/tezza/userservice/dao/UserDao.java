package com.tezza.userservice.dao;

import com.tezza.userservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDao extends JpaRepository<User, Long>,
        JpaSpecificationExecutor<User>, LatestIdDao<User, Long> {

    Optional<User> findByUsername(String username);

    @Override
    @Query("SELECT COALESCE(MAX(s.id), 0) FROM User s")
    Long findLatestId();

    Boolean existsByUsername(String username);

    Boolean existsByUsernameOrEmailOrNationalIdOrPhoneNumber(String username, String email, String nationalId, String phoneNumber);

    boolean existsByPhoneNumberAndStatus(String phoneNumber, String status);

    Boolean existsByPhoneNumberOrNationalId(String phoneNumber, String nationalId);

    Boolean existsByPhoneNumberAndNationalId(String phoneNumber, String nationalId);

    Boolean existsByPhoneNumber(String phoneNumber);

    Optional<User> findByPhoneNumber(String phoneNumber);

    Boolean existsByNationalId(String nationalId);

    Optional<User> findByNationalId(String nationalId);

    Optional<User> findByUserId(String userId);

    Optional<User> findByPhoneNumberAndStatus(String userId, String status);
}
