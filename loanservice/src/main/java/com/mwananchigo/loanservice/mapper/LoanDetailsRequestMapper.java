package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.LoanDetailsRequestDTO;
import com.mwananchigo.loanservice.model.LoanDetailsRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LoanDetailsRequestMapper extends EntityMapper<LoanDetailsRequestDTO, LoanDetailsRequest> {
    @Override
    @Mapping(target = "loanApplication.id", source = "loanApplicationId")
    @Mapping(target = "loanContract.id", source = "loanContractId")
    LoanDetailsRequest toEntity(LoanDetailsRequestDTO dto);

    @Override
    @Mapping(target = "loanApplicationId", source = "loanApplication.id")
    @Mapping(target = "loanContractId", source = "loanContract.id")
    LoanDetailsRequestDTO toDto(LoanDetailsRequest entity);
}
