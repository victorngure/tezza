package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.RepaymentReminderDTO;
import com.mwananchigo.loanservice.model.RepaymentReminder;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface RepaymentReminderMapper extends EntityMapper<RepaymentReminderDTO, RepaymentReminder> {
}
