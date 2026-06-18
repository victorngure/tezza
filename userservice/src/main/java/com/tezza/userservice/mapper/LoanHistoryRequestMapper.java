package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.LoanHistoryRequestDTO;
import com.tezza.userservice.model.LoanHistoryRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LoanHistoryRequestMapper extends EntityMapper<LoanHistoryRequestDTO, LoanHistoryRequest> {
}
