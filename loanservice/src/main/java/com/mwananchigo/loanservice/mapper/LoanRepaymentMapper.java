package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.LoanRepaymentDTO;
import com.mwananchigo.loanservice.model.LoanRepayment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface LoanRepaymentMapper extends EntityMapper<LoanRepaymentDTO, LoanRepayment> {
    @Override
    @Mapping(target = "loanContract.id", source = "loanContractId")
    LoanRepayment toEntity(LoanRepaymentDTO dto);

    @Override
    @Mapping(target = "loanContractId", source = "loanContract.id")
    LoanRepaymentDTO toDto(LoanRepayment entity);
}

