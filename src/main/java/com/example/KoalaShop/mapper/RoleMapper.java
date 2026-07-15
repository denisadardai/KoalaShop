package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.RoleRequest;
import com.example.KoalaShop.dto.response.RoleResponse;
import com.example.KoalaShop.entity.Role;

public final class RoleMapper {

    private RoleMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static RoleResponse toResponse(Role role) {
        if (role == null) {
            return null;
        }

        return new RoleResponse(role.name());
    }

    public static Role toEntity(RoleRequest request) {
        if (request == null || request.name() == null) {
            return null;
        }

        try {
            return Role.valueOf(request.name().toUpperCase());
        } catch (IllegalArgumentException ex) {
            // propagate or return null; choose to rethrow with clearer message
            throw new IllegalArgumentException("Invalid role name: " + request.name(), ex);
        }
    }
}

