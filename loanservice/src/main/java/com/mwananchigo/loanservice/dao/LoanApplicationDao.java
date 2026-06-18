package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanApplicationDao extends JpaRepository<LoanApplication, Long>,
        JpaSpecificationExecutor<LoanApplication>, LatestIdDao {
    @Override
    @Query("SELECT COALESCE(MAX(s.id), 0) FROM LoanApplication s")
    Long findLatestId();

    boolean existsByCustomerIdAndStatusIn(Long customerId, List<String> status);

    boolean existsByCustomerIdAndStatusAndLoanApplicationDate(Long customerId, String status, LocalDate date);

    List<LoanApplication> findTop500ByStatusAndStatusCheckAttemptsLessThan(
            String status,
            Integer retry
    );

    LoanApplication findTopByCustomerIdOrderByIdDesc(Long customerId);

    LoanApplication findTopByCustomerIdAndStatusNotInOrderByIdDesc(Long customerId, List<String> status);

    Boolean existsByNationalIdAndStatus(String nationalId, String status);

    Boolean existsByLoanApplicationReferenceAndStatus(String loanApplicationReference, String status);

    long countByLoanApplicationDate(LocalDate loanApplicationDate);

    @Modifying
    @Query("""
            update LoanApplication la
               set la.disbursementClaimedAt = CURRENT_TIMESTAMP,
                   la.disbursementClaimId = :claimId
             where la.loanApplicationReference = :loanReference
               and la.status = :status
               and la.disbursementClaimedAt is null
            """)
    int claimForDisbursement(
            @Param("loanReference") String loanReference,
            @Param("status") String status,
            @Param("claimId") String claimId
    );

    Optional<LoanApplication> findByLoanApplicationReference(String loanApplicationReference);

}
