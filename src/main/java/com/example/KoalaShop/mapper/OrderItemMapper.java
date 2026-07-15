package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.OrderItemRequest;
import com.example.KoalaShop.dto.response.OrderItemResponse;
import com.example.KoalaShop.entity.Order;
import com.example.KoalaShop.entity.OrderItem;
import com.example.KoalaShop.entity.Product;

import java.math.BigDecimal;

public final class OrderItemMapper {

    private OrderItemMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static OrderItemResponse toResponse(OrderItem item) {
        if (item == null) {
            return null;
        }

        return new OrderItemResponse(
                item.getId(),
                item.getProduct() == null ? null : item.getProduct().getId(),
                item.getProductName(),
                item.getProductSku(),
                item.getBrandName(),
                item.getCategoryName(),
                item.getWeight(),
                item.getUnitPrice(),
                item.getQuantity(),
                item.getSubtotal()
        );
    }

    public static OrderItem toEntity(Order order, Product product, OrderItemRequest request) {
        if (request == null) {
            return null;
        }

        String productName = product == null ? null : product.getName();
        String sku = product == null ? null : product.getSku();
        String brand = product == null || product.getBrand() == null ? null : product.getBrand().getName();
        String category = product == null || product.getCategory() == null ? null : product.getCategory().getName();
        BigDecimal unitPrice = product == null ? BigDecimal.ZERO : product.getPrice();
        BigDecimal weight = product == null ? BigDecimal.ZERO : product.getWeight();
        Integer qty = request.quantity() == null ? 0 : request.quantity();

        OrderItem item = OrderItem.builder()
                .order(order)
                .product(product)
                .productName(productName == null ? "" : productName)
                .productSku(sku == null ? "" : sku)
                .brandName(brand == null ? "" : brand)
                .categoryName(category == null ? "" : category)
                .weight(weight)
                .unitPrice(unitPrice)
                .quantity(qty)
                .subtotal(unitPrice.multiply(BigDecimal.valueOf(qty)))
                .build();

        return item;
    }

    public static void update(OrderItem item, OrderItemRequest request, Product product) {
        item.setProduct(product);
        if (product != null) {
            item.setProductName(product.getName());
            item.setProductSku(product.getSku());
            item.setBrandName(product.getBrand() == null ? null : product.getBrand().getName());
            item.setCategoryName(product.getCategory() == null ? null : product.getCategory().getName());
            item.setUnitPrice(product.getPrice());
            item.setWeight(product.getWeight());
        }
        item.setQuantity(request.quantity());
        item.setSubtotal(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
    }
}

