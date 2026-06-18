package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.AccessRuleDTO;
import com.tezza.userservice.dto.RoleDTO;
import com.tezza.userservice.model.AccessRule;
import com.tezza.userservice.model.Role;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface AccessRuleMapper extends EntityMapper<AccessRuleDTO, AccessRule> {
    @Mapping(target = "role", source = "role", qualifiedByName = "roleId")
    AccessRuleDTO toDto(AccessRule accessRule);

    AccessRule toEntity(AccessRuleDTO accessRuleDTO);

    @Named("roleId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    RoleDTO toDtoRoleId(Role role);
}
