package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.SecurityQuestionDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.dto.UserSecurityQuestionDTO;
import com.tezza.userservice.model.SecurityQuestion;
import com.tezza.userservice.model.User;
import com.tezza.userservice.model.UserSecurityQuestion;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface UserSecurityQuestionMapper extends EntityMapper<UserSecurityQuestionDTO, UserSecurityQuestion> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userSummary")
    @Mapping(target = "securityQuestion", source = "securityQuestion", qualifiedByName = "securityQuestionSummary")
    UserSecurityQuestionDTO toDto(UserSecurityQuestion userSecurityQuestion);

    UserSecurityQuestion toEntity(UserSecurityQuestionDTO userSecurityQuestionDTO);

    @Named("userSummary")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullNames", source = "fullNames")
    @Mapping(target = "username", source = "username")
    UserDTO toDtoUserSummary(User user);

    @Named("securityQuestionSummary")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "question", source = "question")
    @Mapping(target = "userType", source = "userType")
    @Mapping(target = "status", source = "status")
    SecurityQuestionDTO toDtoSecurityQuestionSummary(SecurityQuestion securityQuestion);
}
