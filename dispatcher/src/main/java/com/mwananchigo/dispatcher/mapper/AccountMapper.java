package com.mwananchigo.dispatcher.mapper;

import com.mwananchigo.dispatcher.dto.AccountDTO;
import com.mwananchigo.dispatcher.model.Account;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface AccountMapper extends EntityMapper<AccountDTO, Account> {
}
