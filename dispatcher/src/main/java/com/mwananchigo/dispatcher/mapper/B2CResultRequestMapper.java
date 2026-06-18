package com.mwananchigo.dispatcher.mapper;

import com.mwananchigo.dispatcher.dto.B2CResultRequestDTO;
import com.mwananchigo.dispatcher.model.B2CResultRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface B2CResultRequestMapper extends EntityMapper<B2CResultRequestDTO, B2CResultRequest>{
}
