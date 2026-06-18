package com.tezza.gatewayservice.saga.gatewayservice.mapper;

import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerRequestDTO;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import com.tezza.gatewayservice.saga.ussdservice.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MakerCheckerRequestMapper extends EntityMapper<MakerCheckerRequestDTO, MakerCheckerRequest> {
}
