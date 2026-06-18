package com.mwananchigo.productservice.mapper;

import com.mwananchigo.productservice.dto.ProductRequestDTO;
import com.mwananchigo.productservice.model.ProductRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductRequestMapper extends EntityMapper<ProductRequestDTO, ProductRequest> {
}
