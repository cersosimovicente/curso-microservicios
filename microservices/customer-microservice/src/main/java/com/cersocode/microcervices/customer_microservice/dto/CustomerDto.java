package com.cersocode.microcervices.customer_microservice.dto;

public record CustomerDto(
        String id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String address,
        String city
) {}
