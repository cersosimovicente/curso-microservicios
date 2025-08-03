package com.cersocode.microcervices.customer_microservice.service;

import com.cersocode.microcervices.customer_microservice.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    public CustomerDto createCustomer(CustomerDto customerDto);
    List<CustomerDto> getAllCustomers();
    CustomerDto getCustomerById(String id);
    void deleteCustomerById(String id);
    CustomerDto updateCustomer(String id, CustomerDto customerDto);

}
