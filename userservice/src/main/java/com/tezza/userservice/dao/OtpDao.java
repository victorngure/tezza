package com.tezza.userservice.dao;

import com.tezza.userservice.model.OTP;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Modifying;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface OtpDao extends JpaRepository<OTP, Long>,
        JpaSpecificationExecutor<OTP>, LatestIdDao<OTP, Long> {

    @Override
    @Query("SELECT COALESCE(MAX(s.id), 0) FROM OTP s")
    Long findLatestId();


    @Modifying
    @Transactional
    @Query("UPDATE OTP o SET o.status = 'INACTIVE' " +
            "WHERE o.status = 'PENDING' " +
            "AND (o.phoneNumber = :phone)")
    Integer invalidateOtpByPhone(@Param("phone") String phone);

    @Query("SELECT COUNT(o) FROM OTP o WHERE o.phoneNumber = :phoneNumber AND o.createdAt >= :cutoff")
    Long countOtpsGeneratedAfter(@Param("cutoff") Date cutoff, String phoneNumber);

    Optional<OTP> findByPhoneNumberAndStatusAndCode(String phoneNumber, String status, String code);

    List<OTP> findByPhoneNumberAndStatus(String phoneNumber, String status);
}
