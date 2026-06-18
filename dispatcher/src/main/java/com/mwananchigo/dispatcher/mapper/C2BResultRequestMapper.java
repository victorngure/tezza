package com.mwananchigo.dispatcher.mapper;

import com.mwananchigo.dispatcher.dto.C2BResultRequestDTO;
import com.mwananchigo.dispatcher.model.C2BResultRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface C2BResultRequestMapper extends EntityMapper<C2BResultRequestDTO, C2BResultRequest> {
}
