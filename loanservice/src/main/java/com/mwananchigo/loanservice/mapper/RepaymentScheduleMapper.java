package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.RepaymentScheduleDTO;
import com.mwananchigo.loanservice.dto.RepaymentScheduleRequestDTO;
import com.mwananchigo.loanservice.model.RepaymentSchedule;
import com.mwananchigo.loanservice.model.RepaymentScheduleRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingInheritanceStrategy;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface RepaymentScheduleMapper extends EntityMapper<RepaymentScheduleDTO, RepaymentSchedule> {
    @Override
    @Mappings({
            @Mapping(source = "loanContract.id", target = "loanContractId")
    })
    RepaymentScheduleDTO toDto(RepaymentSchedule entity);

    @Override
    @Mappings({
            @Mapping(source = "loanContractId", target = "loanContract.id")
    })
    RepaymentSchedule toEntity(RepaymentScheduleDTO dto);

    @Override
    @Mappings({
            @Mapping(source = "loanContract.id", target = "loanContractId")
    })
    List<RepaymentScheduleDTO> toDto(List<RepaymentSchedule> entity);
}
