package com.tezza.userservice.dao;

import com.tezza.userservice.model.Onboarding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OnboardingDao extends JpaRepository<Onboarding, Long>,
        JpaSpecificationExecutor<Onboarding> {
    Optional<Onboarding> findTopByPhoneNumberAndNationalIdAndStatusOrderByCreatedAtDesc(
            String phoneNumber,
            String nationalId,
            String status
    );

    Optional<Onboarding> findTopByNationalIdOrderByCreatedAtDesc(String nationalId);
}
