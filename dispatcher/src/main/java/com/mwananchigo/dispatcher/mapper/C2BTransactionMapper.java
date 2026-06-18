package com.mwananchigo.dispatcher.mapper;

import com.mwananchigo.dispatcher.dto.C2BTransactionDTO;
import com.mwananchigo.dispatcher.model.C2BTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface C2BTransactionMapper extends EntityMapper<C2BTransactionDTO, C2BTransaction> {
}
