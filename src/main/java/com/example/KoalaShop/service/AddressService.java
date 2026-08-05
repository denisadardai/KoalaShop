package com.example.KoalaShop.service;

import com.example.KoalaShop.dto.request.AddressRequest;
import com.example.KoalaShop.dto.response.AddressResponse;
import com.example.KoalaShop.entity.Address;
import com.example.KoalaShop.entity.User;
import com.example.KoalaShop.mapper.AddressMapper;
import com.example.KoalaShop.repository.AddressRepository;
import com.example.KoalaShop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AddressService {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressResponse addAddress(AddressRequest addressRequest, UserDetails currentUser) {
        User user = userRepository.findByEmail(currentUser.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        Address address = AddressMapper.toEntity(addressRequest, user);
        Address saved = addressRepository.save(address);
        log.info("Address created successfully with ID: {}", address.getId());
        return AddressMapper.toResponse(saved);
    }
}
