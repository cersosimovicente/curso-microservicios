package com.cersocode.microcervices.customer_microservice.service;

import com.cersocode.microcervices.customer_microservice.dto.CustomerDto;
import com.cersocode.microcervices.customer_microservice.mapper.CustomerMapper;
import com.cersocode.microcervices.customer_microservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerDto createCustomer(CustomerDto customerDto) {
        // Convert CustomerDto to Customer entity
        var customer = customerMapper.toEntity(customerDto);
        // Save the customer entity to the database
        var savedCustomer = customerRepository.save(customer);
        // Convert the saved Customer entity back to CustomerDto
        return customerMapper.toDto(savedCustomer);
    }

    @Override
    public List<CustomerDto> getAllCustomers() {
        // Fetch all customers from the repository
        var customers = customerRepository.findAll();
        // Convert the list of Customer entities to a list of CustomerDto
        return customers.stream()
                .map(customerMapper::toDto)
                .toList();
    }
    @Override
    public CustomerDto getCustomerById(String id) {
        // Fetch the customer by ID from the repository
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        // Convert the Customer entity to CustomerDto
        return customerMapper.toDto(customer);
    }
    @Override
    public void deleteCustomerById(String id) {
        // Check if the customer exists before deleting
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found with id: " + id);
        }
        // Delete the customer by ID
        customerRepository.deleteById(id);
    }

    @Override
    public CustomerDto updateCustomer(String id, CustomerDto customerDto) {
        // Check if the customer exists
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found with id: " + id);
        }
        // Convert CustomerDto to Customer entity
        var customer = customerMapper.toEntity(customerDto);
        // Set the ID of the customer entity to the provided ID
        customer.setId(id);
        // Save the updated customer entity to the database
        var updatedCustomer = customerRepository.save(customer);
        // Convert the updated Customer entity back to CustomerDto
        return customerMapper.toDto(updatedCustomer);
    }

}
