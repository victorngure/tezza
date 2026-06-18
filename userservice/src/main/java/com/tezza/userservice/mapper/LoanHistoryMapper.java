package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.LoanHistoryDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.model.LoanHistory;
import com.tezza.userservice.model.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface LoanHistoryMapper {
    @Named("withUser")
    @Mapping(target = "user", source = "user", qualifiedByName = "userId")
    LoanHistoryDTO toDto(LoanHistory loanHistory);

    @IterableMapping(qualifiedByName = "withUser")
    List<LoanHistoryDTO> toDtoList(List<LoanHistory> loanHistory);

    @Named("withoutUser")
    @Mapping(target = "user", ignore = true)
    LoanHistoryDTO toDtoWithoutUser(LoanHistory loanHistory);

    @IterableMapping(qualifiedByName = "withoutUser")
    List<LoanHistoryDTO> toDtoListWithoutUser(List<LoanHistory> loanHistories);

    LoanHistory toEntity(LoanHistoryDTO loanHistoryDto);
    List<LoanHistory> toEntityList(List<LoanHistoryDTO> loanHistoryDtos);

    @Named("userId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullNames", source = "fullNames")
    UserDTO toDtoUserId(User user);
}
