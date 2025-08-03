package com.cersocode.microcervices.customer_microservice.repository;

import com.cersocode.microcervices.customer_microservice.entity.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends MongoRepository<Customer, String> {
}
