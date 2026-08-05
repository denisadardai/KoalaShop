package com.example.KoalaShop.dto.response;
import com.example.KoalaShop.entity.Brand;
import com.example.KoalaShop.entity.MainCategory;
import com.example.KoalaShop.entity.Subcategory;
import java.math.BigDecimal;

public record ProductFilter(
        String name,
        Brand brand,
        MainCategory mainCategory,
        Subcategory subcategory,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        Boolean inStock
) {
}