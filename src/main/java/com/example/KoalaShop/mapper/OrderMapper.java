package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.OrderRequest;
import com.example.KoalaShop.dto.response.OrderItemResponse;
import com.example.KoalaShop.dto.response.OrderResponse;
import com.example.KoalaShop.entity.Address;
import com.example.KoalaShop.entity.Order;
import com.example.KoalaShop.entity.OrderStatus;
import com.example.KoalaShop.entity.User;

import java.math.BigDecimal;
import java.time.Instant;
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

    public static Order toEntity(OrderRequest request, User user, Address address) {
        if (request == null) {
            return null;
        }

        return Order.builder()
                .orderNumber(request.orderNumber())
                .status(OrderStatus.PENDING)
                .subtotal(BigDecimal.ZERO)
                .shippingCost(BigDecimal.ZERO)
                .discount(BigDecimal.ZERO)
                .total(BigDecimal.ZERO)
                .placedAt(Instant.now())
                .user(user)
                .shippingAddress(address)
                .build();
    }

    public static void update(Order order, OrderRequest request, User user, Address address) {
        if (request.orderNumber() != null) {
            order.setOrderNumber(request.orderNumber());
        }
        if (user != null) {
            order.setUser(user);
        }
        if (address != null) {
            order.setShippingAddress(address);
        }
        // Totals and items are typically recalculated elsewhere
    }
}

