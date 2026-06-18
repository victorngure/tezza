package com.mwananchigo.loanservice.dao;

import com.mwananchigo.loanservice.model.RepaymentReminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepaymentReminderDao extends JpaRepository<RepaymentReminder, Long>,
        JpaSpecificationExecutor<RepaymentReminder> {
    List<RepaymentReminder> findByActiveTrueOrderByDaysOffsetAsc();
}
