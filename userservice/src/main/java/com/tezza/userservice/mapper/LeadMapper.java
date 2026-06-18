package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.LeadDTO;
import com.tezza.userservice.model.Lead;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LeadMapper extends EntityMapper<LeadDTO, Lead> {
}
