package com.mwananchigo.productservice.mapper;

import com.mwananchigo.productservice.dto.ChargeRequestDTO;
import com.mwananchigo.productservice.model.ChargeRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ChargesRequestMapper extends EntityMapper<ChargeRequestDTO, ChargeRequest> {
}
