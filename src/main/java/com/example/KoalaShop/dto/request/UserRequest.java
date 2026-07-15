package com.example.KoalaShop.dto.request;

import java.util.Set;

public record UserRequest(
        String firstName,
        String lastName,
        String email,
        String password,
        Boolean enabled,
        Set<Long> roleIds
) {
}

