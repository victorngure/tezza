package com.tezza.gatewayservice.saga.gatewayservice.mapper;

import com.tezza.gatewayservice.saga.gatewayservice.dto.AppVersionPolicyDTO;
import com.tezza.gatewayservice.saga.gatewayservice.model.AppVersionPolicy;
import com.tezza.gatewayservice.saga.ussdservice.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AppVersionPolicyMapper extends EntityMapper<AppVersionPolicyDTO, AppVersionPolicy> {
}
