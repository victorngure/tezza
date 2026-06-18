package com.tezza.gatewayservice.saga.gatewayservice.mapper;

import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerApprovalDTO;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerApproval;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import com.tezza.gatewayservice.saga.ussdservice.mapper.EntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MakerCheckerApprovalMapper extends EntityMapper<MakerCheckerApprovalDTO, MakerCheckerApproval> {

    @Override
    @Mapping(target = "makerCheckerRequest", source = "makerCheckerRequestId")
    MakerCheckerApproval toEntity(MakerCheckerApprovalDTO dto);

    @Override
    @Mapping(target = "makerCheckerRequestId", source = "makerCheckerRequest.id")
    MakerCheckerApprovalDTO toDto(MakerCheckerApproval entity);

    default MakerCheckerRequest map(Long value) {
        if (value == null) {
            return null;
        }
        MakerCheckerRequest request = new MakerCheckerRequest();
        request.setId(value);
        return request;
    }
}
