package com.example.KoalaShop.controller;


import com.example.KoalaShop.dto.request.AddProductRequest;
import com.example.KoalaShop.dto.response.ProductFilter;
import com.example.KoalaShop.dto.response.ProductResponse;
import com.example.KoalaShop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService stockService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<ProductResponse> addProduct(@RequestBody AddProductRequest addProductRequest) {
        ProductResponse productResponse = stockService.addProductInStock(addProductRequest);
        return ResponseEntity.ok(productResponse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/price")
    public ResponseEntity<Void> updateProductPrice(
            @PathVariable Long id,
            @RequestBody BigDecimal newPrice) {
        stockService.updateProductPrice(id, newPrice);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable Long id) {
        ProductResponse productResponse = stockService.getProductById(id);
        return ResponseEntity.ok(productResponse);
    }

    @GetMapping
    public Page<ProductResponse> getProducts(
            ProductFilter filter,
            Pageable pageable) {

        return stockService.getProducts(filter, pageable);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {

        stockService.softDeleteProduct(id);

        return ResponseEntity.noContent().build();
    }
}
