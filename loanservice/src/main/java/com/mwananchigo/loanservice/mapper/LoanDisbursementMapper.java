package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.LoanDetailsDTO;
import com.mwananchigo.loanservice.model.LoanDisbursement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingInheritanceStrategy;
import org.mapstruct.Mappings;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface LoanDisbursementMapper extends EntityMapper<LoanDetailsDTO, LoanDisbursement> {
    @Override
    @Mappings({
        @Mapping(source = "loanApplication.id", target = "loanApplicationId"),
        @Mapping(source = "loanContract.id", target = "loanContractId")
    })
    LoanDetailsDTO toDto(LoanDisbursement entity);

    @Override
    @Mappings({
        @Mapping(source = "loanApplicationId", target = "loanApplication.id"),
        @Mapping(source = "loanContractId", target = "loanContract.id")
    })
    LoanDisbursement toEntity(LoanDetailsDTO dto);
}

