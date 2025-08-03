package com.cersocode.microcervices.customer_microservice.mapper;

import com.cersocode.microcervices.customer_microservice.dto.CustomerDto;
import com.cersocode.microcervices.customer_microservice.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);
    CustomerDto toDto(Customer customer);
    Customer toEntity(CustomerDto customerDto);
}
