package com.mwananchigo.productservice.mapper;

import com.mwananchigo.productservice.dto.ChargeDTO;
import com.mwananchigo.productservice.dto.ProductDTO;
import com.mwananchigo.productservice.model.Charge;
import com.mwananchigo.productservice.model.Product;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface ChargeMapper extends EntityMapper<ChargeDTO, Charge> {
    @Named("withProduct")
    @Mapping(target = "product", source = "product", qualifiedByName = "productId")
    ChargeDTO toDto(Charge charge);

    @IterableMapping(qualifiedByName = "withProduct")
    List<ChargeDTO> toDtoList(List<Charge> charges);

    @Named("withoutProduct")
    @Mapping(target = "product", ignore = true)
    ChargeDTO toDtoWithoutProduct(Charge charge);

    @IterableMapping(qualifiedByName = "withoutProduct")
    List<ChargeDTO> toDtoListWithoutProduct(List<Charge> charges);

    Charge toEntity(ChargeDTO chargeDTO);
    List<Charge> toEntityList(List<ChargeDTO> chargeDTOS);

    @Named("productId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "productName", source = "productName")
    ProductDTO toDtoProductId(Product product);
}
