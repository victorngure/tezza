package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.model.LoanContract;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingInheritanceStrategy;
import org.mapstruct.Mappings;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface LoanContractMapper extends EntityMapper<LoanContractDTO, LoanContract> {
    @Override
    @Mapping(source = "loanApplication.id", target = "loanApplicationId")
    //@Mapping(source = "loanApplication.phoneNumber", target = "phoneNumber")
    LoanContractDTO toDto(LoanContract entity);

    @Override
    @Mappings({@Mapping(source = "loanApplicationId", target = "loanApplication.id")})
    LoanContract toEntity(LoanContractDTO dto);
}
