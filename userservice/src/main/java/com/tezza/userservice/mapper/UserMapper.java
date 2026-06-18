package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.RoleDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.model.Role;
import com.tezza.userservice.model.User;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface UserMapper extends EntityMapper<UserDTO, User> {
    @Mapping(target = "role", source = "role", qualifiedByName = "roleId")
    UserDTO toDto(User user);

    User toEntity(UserDTO userDTO);

    @Named("roleId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    RoleDTO toDtoRoleId(Role role);
}
