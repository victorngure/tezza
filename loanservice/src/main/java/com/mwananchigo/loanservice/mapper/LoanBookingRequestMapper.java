package com.mwananchigo.loanservice.mapper;

import com.mwananchigo.loanservice.dto.LoanBookingRequestDTO;
import com.mwananchigo.loanservice.model.LoanBookingRequest;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LoanBookingRequestMapper extends EntityMapper<LoanBookingRequestDTO, LoanBookingRequest> {

    @Override
    @Mapping(target = "loanApplication.id", source = "loanApplicationId")
    LoanBookingRequest toEntity(LoanBookingRequestDTO dto);

    @Override
    @Mapping(target = "loanApplicationId", source = "loanApplication.id")
    LoanBookingRequestDTO toDto(LoanBookingRequest entity);
}

