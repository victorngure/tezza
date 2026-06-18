package com.mwananchigo.dispatcher.mapper;

import com.mwananchigo.dispatcher.dto.B2CDisbursementRequestDTO;
import com.mwananchigo.dispatcher.model.B2CDisbursementRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface B2CDisbursementRequestMapper extends EntityMapper<B2CDisbursementRequestDTO, B2CDisbursementRequest> {
}
