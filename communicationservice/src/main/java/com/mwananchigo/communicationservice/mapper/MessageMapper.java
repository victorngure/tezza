package com.mwananchigo.communicationservice.mapper;

import com.mwananchigo.communicationservice.dto.MessageDTO;
import com.mwananchigo.communicationservice.model.Message;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface MessageMapper extends EntityMapper<MessageDTO, Message> {
}
