package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.RepaymentSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface RepaymentScheduleDao extends JpaRepository<RepaymentSchedule, Long>,
        JpaSpecificationExecutor<RepaymentSchedule>, LatestIdDao {
    @Override
    @Query("SELECT COALESCE(MAX(s.id), 0) FROM RepaymentSchedule s")
    Long findLatestId();

    List<RepaymentSchedule> findByLoanContractId(Long loanContractId);

    @Query("SELECT rs FROM RepaymentSchedule rs " +
            "LEFT JOIN FETCH rs.loanContract lc " +
            "LEFT JOIN FETCH lc.loanApplication la " +
            "WHERE rs.dueDate BETWEEN :fromDate AND :toDate " +
            "AND rs.status IN :statuses")
    List<RepaymentSchedule> findDueSchedulesForReminder(
            @Param("fromDate") Date fromDate,
            @Param("toDate") Date toDate,
            @Param("statuses") List<String> statuses
    );
}
