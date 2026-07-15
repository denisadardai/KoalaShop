package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.CartItemRequest;
import com.example.KoalaShop.dto.response.CartItemResponse;
import com.example.KoalaShop.entity.Cart;
import com.example.KoalaShop.entity.CartItem;
import com.example.KoalaShop.entity.Product;

public final class CartItemMapper {

    private CartItemMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static CartItemResponse toResponse(CartItem item) {
        if (item == null) {
            return null;
        }

        Product p = item.getProduct();

        return new CartItemResponse(
                item.getId(),
                p == null ? null : p.getId(),
                p == null ? null : p.getName(),
                item.getQuantity(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
    }

    public static CartItem toEntity(Cart cart, Product product, CartItemRequest request) {
        if (request == null) {
            return null;
        }

        return CartItem.builder()
                .cart(cart)
                .product(product)
                .quantity(request.quantity())
                .build();
    }

    public static void update(CartItem item, CartItemRequest request, Product product) {
        item.setProduct(product);
        item.setQuantity(request.quantity());
    }
}

