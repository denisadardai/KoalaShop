package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.AddressRequest;
import com.example.KoalaShop.dto.response.AddressResponse;
import com.example.KoalaShop.entity.Address;
import com.example.KoalaShop.entity.User;

public final class AddressMapper {

    private AddressMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static AddressResponse toResponse(Address address) {
        if (address == null) {
            return null;
        }

        return new AddressResponse(
                address.getId(),
                address.getCountry(),
                address.getCity(),
                address.getCounty(),
                address.getStreet(),
                address.getStreetNumber(),
                address.getApartment(),
                address.getPostalCode(),
                address.getDefaultAddress(),
                address.getPhoneNumber(),
                address.getRecipientFirstName(),
                address.getRecipientLastName(),
                address.getUser() == null ? null : address.getUser().getId(),
                address.getCreatedAt(),
                address.getUpdatedAt()
        );
    }

    public static Address toEntity(AddressRequest request, User user) {
        if (request == null) {
            return null;
        }

        return Address.builder()
                .country(request.country())
                .city(request.city())
                .county(request.county())
                .street(request.street())
                .streetNumber(request.streetNumber())
                .apartment(request.apartment())
                .postalCode(request.postalCode())
                .defaultAddress(request.defaultAddress() == null ? false : request.defaultAddress())
                .phoneNumber(request.phoneNumber())
                .recipientFirstName(request.recipientFirstName())
                .recipientLastName(request.recipientLastName())
                .user(user)
                .build();
    }

    public static void update(Address address, AddressRequest request, User user) {
        address.setCountry(request.country());
        address.setCity(request.city());
        address.setCounty(request.county());
        address.setStreet(request.street());
        address.setStreetNumber(request.streetNumber());
        address.setApartment(request.apartment());
        address.setPostalCode(request.postalCode());
        address.setDefaultAddress(request.defaultAddress() == null ? false : request.defaultAddress());
        address.setPhoneNumber(request.phoneNumber());
        address.setRecipientFirstName(request.recipientFirstName());
        address.setRecipientLastName(request.recipientLastName());
        if (user != null) {
            address.setUser(user);
        }
    }
}

