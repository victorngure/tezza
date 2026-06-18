package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.SecurityQuestionDTO;
import com.tezza.userservice.model.SecurityQuestion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SecurityQuestionMapper extends EntityMapper<SecurityQuestionDTO, SecurityQuestion> {
}
