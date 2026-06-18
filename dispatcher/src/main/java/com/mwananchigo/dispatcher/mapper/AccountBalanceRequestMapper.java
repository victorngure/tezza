package com.mwananchigo.dispatcher.mapper;

import com.mwananchigo.dispatcher.dto.AccountBalanceRequestDTO;
import com.mwananchigo.dispatcher.model.AccountBalanceRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface AccountBalanceRequestMapper extends EntityMapper<AccountBalanceRequestDTO, AccountBalanceRequest> {
}
