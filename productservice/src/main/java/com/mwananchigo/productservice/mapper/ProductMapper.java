package com.mwananchigo.productservice.mapper;

import com.mwananchigo.productservice.dto.ProductDTO;
import com.mwananchigo.productservice.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingInheritanceStrategy;

@Mapper(
        componentModel = "spring",
        mappingInheritanceStrategy = MappingInheritanceStrategy.AUTO_INHERIT_FROM_CONFIG
)
public interface ProductMapper extends EntityMapper<ProductDTO, Product> {

}
