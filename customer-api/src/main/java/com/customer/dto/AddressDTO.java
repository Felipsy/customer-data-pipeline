package com.customer.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Current customer address from CUSTOMER_ADDRESS")
public record AddressDTO(
        String street,
        String number,
        String city,
        String state,
        String country
) {}
