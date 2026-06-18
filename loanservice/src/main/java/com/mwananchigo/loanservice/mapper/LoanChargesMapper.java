package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.LoanChargesDTO;
import com.mwananchigo.loanservice.model.LoanCharges;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface LoanChargesMapper extends EntityMapper<LoanChargesDTO, LoanCharges> {

}
