package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.UserRequest;
import com.example.KoalaShop.dto.response.UserResponse;
import com.example.KoalaShop.entity.Role;
import com.example.KoalaShop.entity.User;

import java.util.Set;
import java.util.stream.Collectors;

public final class UserMapper {

    private UserMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static UserResponse toResponse(User user) {
        if (user == null) {
            return null;
        }

        Set<String> roles = user.getRoles() == null ? Set.of() : user.getRoles().stream()
                .map(Role::name)
                .collect(Collectors.toSet());

        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.isEnabled(),
                roles,
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    public static User toEntity(UserRequest request, Set<Role> roles) {
        if (request == null) {
            return null;
        }

        return User.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .password(request.password())
                .enabled(request.enabled() == null ? true : request.enabled())
                .roles(roles)
                .build();
    }

    public static void update(User user, UserRequest request, Set<Role> roles) {
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        if (request.password() != null) {
            user.setPassword(request.password());
        }
        if (request.enabled() != null) {
            user.setEnabled(request.enabled());
        }
        if (roles != null) {
            user.setRoles(roles);
        }
    }
}

