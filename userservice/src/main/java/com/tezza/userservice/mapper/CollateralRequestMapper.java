package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.CollateralRequestDTO;
import com.tezza.userservice.model.CollateralRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CollateralRequestMapper extends EntityMapper<CollateralRequestDTO, CollateralRequest> {

}
