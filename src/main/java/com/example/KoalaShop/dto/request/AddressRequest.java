package com.example.KoalaShop.dto.request;

public record AddressRequest(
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
        Long userId
) {
}

