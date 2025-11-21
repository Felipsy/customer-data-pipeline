package com.customer.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Customer payload published to Kafka")
public record CustomerDTO(
        Long customerId,
        String firstName,
        String lastName,
        Integer birthDay,
        Integer birthMonth,
        Integer birthYear,
        String email,
        AddressDTO address,
        String receivedAt
) {}
