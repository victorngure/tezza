package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.OnboardingDTO;
import com.tezza.userservice.model.Onboarding;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OnboardingMapper extends EntityMapper<OnboardingDTO, Onboarding> {

}
