package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.ProductRequest;
import com.example.KoalaShop.dto.response.ProductResponse;
import com.example.KoalaShop.entity.Brand;
import com.example.KoalaShop.entity.Category;
import com.example.KoalaShop.entity.Product;

public final class ProductMapper {

    private ProductMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getSku(),
                product.getActive(),
                product.getWeight(),
                product.getImageUrl(),
                product.getCategory().getName(),
                product.getBrand().getName(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    public static Product toEntity(ProductRequest request,
                                   Category category,
                                   Brand brand) {
        return Product.builder()
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .stockQuantity(request.stockQuantity())
                .sku(request.sku())
                .weight(request.weight())
                .imageUrl(request.imageUrl())
                .active(true)
                .category(category)
                .brand(brand)
                .build();
    }

    public static void update(Product product,
                              ProductRequest request,
                              Category category,
                              Brand brand) {
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStockQuantity(request.stockQuantity());
        product.setSku(request.sku());
        product.setWeight(request.weight());
        product.setImageUrl(request.imageUrl());
        product.setCategory(category);
        product.setBrand(brand);
    }
}