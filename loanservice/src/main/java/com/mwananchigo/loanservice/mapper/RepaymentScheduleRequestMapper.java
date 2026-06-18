package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.RepaymentScheduleRequestDTO;
import com.mwananchigo.loanservice.model.RepaymentScheduleRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface RepaymentScheduleRequestMapper extends EntityMapper<RepaymentScheduleRequestDTO, RepaymentScheduleRequest> {
    @Override
    @Mappings({
        @Mapping(source = "loanContract.id", target = "loanContractId")
    })
    RepaymentScheduleRequestDTO toDto(RepaymentScheduleRequest entity);

    @Override
    @Mappings({
        @Mapping(source = "loanContractId", target = "loanContract.id")
    })
    RepaymentScheduleRequest toEntity(RepaymentScheduleRequestDTO dto);
}

