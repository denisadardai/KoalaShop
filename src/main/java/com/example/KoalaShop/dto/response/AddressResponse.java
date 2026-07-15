package com.example.KoalaShop.dto.response;

import java.time.LocalDateTime;

public record AddressResponse(
        Long id,
        String country,
        String city,
        String county,
        String street,
        String streetNumber,
        String apartment,
        String postalCode,
        Boolean defaultAddress,
        String phoneNumber,
        String recipientFirstName,
        String recipientLastName,
        Long userId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

