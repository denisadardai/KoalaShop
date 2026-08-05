package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.response.OrderItemResponse;
import com.example.KoalaShop.dto.response.OrderResponse;
import com.example.KoalaShop.entity.Address;
import com.example.KoalaShop.entity.Order;
import com.example.KoalaShop.entity.User;

import java.util.List;
import java.util.stream.Collectors;

public final class OrderMapper {

    private OrderMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static OrderResponse toResponse(Order order) {
        if (order == null) {
            return null;
        }

        List<OrderItemResponse> items = order.getOrderItems() == null ? List.of() : order.getOrderItems().stream()
                .map(OrderItemMapper::toResponse)
                .collect(Collectors.toList());

        return new OrderResponse(
                order.getId(),
                order.getOrderNumber(),
                order.getStatus() == null ? null : order.getStatus().name(),
                order.getSubtotal(),
                order.getShippingCost(),
                order.getDiscount(),
                order.getTotal(),
                order.getPlacedAt(),
                order.getUser() == null ? null : order.getUser().getId(),
                order.getShippingAddress() == null ? null : order.getShippingAddress().getId(),
                items,
                order.getCreatedAt(),
                order.getUpdatedAt()
        );
    }


    public static void update(Order order, User user, Address address) {
        if (user != null) {
            order.setUser(user);
        }
        if (address != null) {
            order.setShippingAddress(address);
        }
        // Totals and items are typically recalculated elsewhere
    }
}

