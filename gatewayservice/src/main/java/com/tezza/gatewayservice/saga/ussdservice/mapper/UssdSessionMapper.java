package com.tezza.gatewayservice.saga.ussdservice.mapper;

import com.tezza.gatewayservice.saga.ussdservice.dto.UssdSessionDTO;
import com.tezza.gatewayservice.saga.ussdservice.model.UssdSession;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UssdSessionMapper extends EntityMapper<UssdSessionDTO, UssdSession>{

}
