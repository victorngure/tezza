package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.ScoreCardDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.model.ScoreCard;
import com.tezza.userservice.model.User;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface ScoreCardMapper {
    @Mapping(target = "user", source = "user", qualifiedByName = "userId")
    ScoreCardDTO toDto(ScoreCard scoreCard);

    ScoreCard toEntity(ScoreCardDTO scoreCardDTO);

    @Named("userId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullNames", source = "fullNames")
    UserDTO toDtoUserId(User user);
}
