package com.mwananchigo.dispatcher.mapper;

import com.mwananchigo.dispatcher.dto.B2CTransactionDTO;
import com.mwananchigo.dispatcher.model.B2CTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface B2CTransactionMapper extends EntityMapper<B2CTransactionDTO, B2CTransaction>{
}
