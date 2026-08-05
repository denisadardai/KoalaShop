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
                product.getCategory().getMainCategory() == null ? null : product.getCategory().getMainCategory().getDisplayName(),
                product.getCategory().getSubcategory() == null ? null : product.getCategory().getSubcategory().getDisplayName(),
                product.getBrand() == null ? null : product.getBrand().getDisplayName(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    public static Product toEntity(ProductRequest request, Category category, Brand brand) {
        return Product.builder()
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .currency(request.currency())
                .stockQuantity(request.stockQuantity())
                .sku(request.sku())
                .weight(request.weight())
                .unitOfMeasure(request.unitOfMeasure())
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