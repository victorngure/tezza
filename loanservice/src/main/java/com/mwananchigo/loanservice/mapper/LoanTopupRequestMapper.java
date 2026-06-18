package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.LoanTopupRequestDTO;
import com.mwananchigo.loanservice.model.LoanTopupRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingInheritanceStrategy;
import org.mapstruct.Mappings;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface LoanTopupRequestMapper extends EntityMapper<LoanTopupRequestDTO, LoanTopupRequest> {
    @Override
    @Mapping(source = "loanApplication.id", target = "loanApplicationId")
    LoanTopupRequestDTO toDto(LoanTopupRequest entity);

    @Override
    @Mappings({@Mapping(source = "loanApplicationId", target = "loanApplication.id")})
    LoanTopupRequest toEntity(LoanTopupRequestDTO dto);
}

