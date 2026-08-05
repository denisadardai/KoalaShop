package com.example.KoalaShop.controller;

import com.example.KoalaShop.dto.request.AddressRequest;
import com.example.KoalaShop.dto.response.AddressResponse;
import com.example.KoalaShop.service.AddressService;
import com.example.KoalaShop.util.CurrentUserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/address")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;
    private final CurrentUserProvider currentUserProvider;

    @PostMapping("/add")
    public AddressResponse addAddress(AddressRequest addressReq) {
        UserDetails currentUser = currentUserProvider.getRequiredCurrentUser();
        return addressService.addAddress(addressReq, currentUser);
    }
}
