package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.LoanContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoanContractDao extends JpaRepository<LoanContract, Long>,
        JpaSpecificationExecutor<LoanContract>, LatestIdDao {
    @Override
    @Query("SELECT COALESCE(MAX(s.id), 0) FROM LoanContract s")
    Long findLatestId();

    LoanContract findByLoanApplicationId(Long loanApplicationId);

    Optional<LoanContract> findByLoanReference(String loanReference);

    boolean existsByCustomerIdAndStatusIn(Long customerId, List<String> status);

    List<LoanContract> findByStatusIn(List<String> statuses);

    Optional<LoanContract> findFirstByNationalIdAndStatusNotInOrderByIdDesc(String nationalId, List<String> status);
}
