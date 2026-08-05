package com.example.KoalaShop.specification;

import com.example.KoalaShop.entity.Brand;
import com.example.KoalaShop.entity.MainCategory;
import com.example.KoalaShop.entity.Product;
import com.example.KoalaShop.entity.Subcategory;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public final class ProductSpecification {

    private ProductSpecification() {
    }

    public static Specification<Product> hasName(String name) {
        return (root, _, cb) ->
                (name == null || name.isBlank())
                        ? cb.conjunction()
                        : cb.like(
                        cb.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%"
                );
    }

    public static Specification<Product> hasBrand(Brand brand) {
        return (root, _, cb) ->
                brand == null
                        ? cb.conjunction()
                        : cb.equal(root.get("brand"), brand);
    }

    public static Specification<Product> hasMainCategory(MainCategory mainCategory) {
        return (root, _, cb) ->
                mainCategory == null
                        ? cb.conjunction()
                        : cb.equal(
                        root.get("category").get("mainCategory"),
                        mainCategory
                );
    }

    public static Specification<Product> hasSubcategory(Subcategory subcategory) {
        return (root, _, cb) ->
                subcategory == null
                        ? cb.conjunction()
                        : cb.equal(
                        root.get("category").get("subcategory"),
                        subcategory
                );
    }

    public static Specification<Product> minPrice(BigDecimal minPrice) {
        return (root, _, cb) ->
                minPrice == null
                        ? cb.conjunction()
                        : cb.greaterThanOrEqualTo(
                        root.get("price"),
                        minPrice
                );
    }

    public static Specification<Product> maxPrice(BigDecimal maxPrice) {
        return (root, _, cb) ->
                maxPrice == null
                        ? cb.conjunction()
                        : cb.lessThanOrEqualTo(
                        root.get("price"),
                        maxPrice
                );
    }

    public static Specification<Product> inStock(Boolean inStock) {
        return (root, _, cb) ->
                inStock == null
                        ? cb.conjunction()
                        : (inStock
                        ? cb.greaterThan(root.get("stockQuantity"), 0)
                        : cb.equal(root.get("stockQuantity"), 0));
    }
}