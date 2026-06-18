package com.tezza.gatewayservice.saga.gatewayservice.mapper;

import com.tezza.gatewayservice.saga.gatewayservice.dto.DeviceDTO;
import com.tezza.gatewayservice.saga.gatewayservice.model.Device;
import com.tezza.gatewayservice.saga.ussdservice.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DeviceMapper extends EntityMapper<DeviceDTO, Device> {
}
