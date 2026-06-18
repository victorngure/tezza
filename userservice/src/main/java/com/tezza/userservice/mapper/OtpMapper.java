package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.OTPDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.model.OTP;
import com.tezza.userservice.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface OtpMapper {
    @Mapping(target = "user", source = "user", qualifiedByName = "userId")
    OTPDTO toDto(OTP otp);

    OTP toEntity(OTPDTO otpDto);

    @Named("userId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullNames", source = "fullNames")
    UserDTO toDtoUserId(User user);
}
