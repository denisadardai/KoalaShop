package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.CartRequest;
import com.example.KoalaShop.dto.response.CartItemResponse;
import com.example.KoalaShop.dto.response.CartResponse;
import com.example.KoalaShop.entity.Cart;
import com.example.KoalaShop.entity.User;

import java.util.List;
import java.util.stream.Collectors;

public final class CartMapper {

    private CartMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static CartResponse toResponse(Cart cart) {
        if (cart == null) {
            return null;
        }

        List<CartItemResponse> items = cart.getItems() == null ? List.of() : cart.getItems().stream()
                .map(CartItemMapper::toResponse)
                .collect(Collectors.toList());

        return new CartResponse(
                cart.getId(),
                cart.getUser() == null ? null : cart.getUser().getId(),
                items,
                cart.getCreatedAt(),
                cart.getUpdatedAt()
        );
    }

    public static Cart toEntity(CartRequest request, User user) {
        if (request == null) {
            return null;
        }

        return Cart.builder()
                .user(user)
                .build();
    }

    public static void update(Cart cart, CartRequest request, User user) {
        if (user != null) {
            cart.setUser(user);
        }
        // Items are managed separately (add/remove) to preserve cascade semantics
    }
}

