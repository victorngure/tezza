package com.tezza.userservice.mapper;

import com.tezza.userservice.dto.CustomerDTO;
import com.tezza.userservice.model.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper extends EntityMapper<CustomerDTO, Customer> {
}
