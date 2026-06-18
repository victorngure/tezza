package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.PasswordResetRequestDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.model.PasswordResetRequest;
import com.tezza.userservice.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface PasswordResetRequestMapper extends EntityMapper<PasswordResetRequestDTO, PasswordResetRequest> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userSummary")
    PasswordResetRequestDTO toDto(PasswordResetRequest passwordResetRequest);

    PasswordResetRequest toEntity(PasswordResetRequestDTO passwordResetRequestDTO);

    @Named("userSummary")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullNames", source = "fullNames")
    @Mapping(target = "username", source = "username")
    UserDTO toDtoUserSummary(User user);
}
