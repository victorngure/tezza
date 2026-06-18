package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.CollateralDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.model.Collateral;
import com.tezza.userservice.model.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface CollateralMapper {

    @Named("withUser")
    @Mapping(target = "user", source = "user", qualifiedByName = "userId")
    CollateralDTO toDto(Collateral collateral);

    @IterableMapping(qualifiedByName = "withUser")
    List<CollateralDTO> toDtoList(List<Collateral> collaterals);

    @Named("withoutUser")
    @Mapping(target = "user", ignore = true)
    CollateralDTO toDtoWithoutUser(Collateral collateral);

    @IterableMapping(qualifiedByName = "withoutUser")
    List<CollateralDTO> toDtoListWithoutUser(List<Collateral> collaterals);

    Collateral toEntity(CollateralDTO collateralDto);
    List<Collateral> toEntityList(List<CollateralDTO> collateralDtos);

    @Named("userId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullNames", source = "fullNames")
    UserDTO toDtoUserId(User user);
}

