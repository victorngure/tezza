package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.RoleDTO;
import com.tezza.userservice.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface RoleMapper extends EntityMapper<RoleDTO, Role> {
}
