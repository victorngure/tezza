package com.tezza.gatewayservice.saga.gatewayservice.mapper;

import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerConfigDTO;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerConfig;
import com.tezza.gatewayservice.saga.ussdservice.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MakerCheckerConfigMapper extends EntityMapper<MakerCheckerConfigDTO, MakerCheckerConfig> {
}
