package com.example.KoalaShop.service;

import com.example.KoalaShop.dto.request.AddProductRequest;
import com.example.KoalaShop.dto.response.ProductFilter;
import com.example.KoalaShop.dto.response.ProductResponse;
import com.example.KoalaShop.entity.CartItem;
import com.example.KoalaShop.entity.Category;
import com.example.KoalaShop.entity.Product;
import com.example.KoalaShop.exception.ProductInsufficientStockException;
import com.example.KoalaShop.mapper.CategoryMapper;
import com.example.KoalaShop.mapper.ProductMapper;
import com.example.KoalaShop.repository.CategoryRepository;
import com.example.KoalaShop.repository.ProductRepository;
import com.example.KoalaShop.specification.ProductSpecification;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public ProductResponse addProductInStock(AddProductRequest addProductRequest) {
        Category category = CategoryMapper.toEntity(addProductRequest.categoryRequest());
        Category savedCategory = categoryRepository.save(category);
        Product productEntity = ProductMapper.toEntity(
                addProductRequest.productRequest(),
                savedCategory,
                addProductRequest.brandRequest().name());

        Product addedProduct = productRepository.save(productEntity);
        log.info("Added product into stock");
        return ProductMapper.toResponse(addedProduct);
    }

    @Transactional
    public ProductResponse getProductById(Long id) {
        return productRepository.findByIdWithCategory(id)
                .map(ProductMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Transactional
    public void updateProductPrice(Long id, BigDecimal newPrice) {

        Product product = productRepository.findById(id)
                .orElseThrow();
        product.setPrice(newPrice);
        log.info("Product price updated for " + product.getName()+
                        " to New Price: " + newPrice);

    }

    public void validateStock(List<CartItem> items) {
        items.stream()
                .filter(item -> item.getProduct().getStockQuantity() < item.getQuantity())
                .findFirst()
                .ifPresent(item -> {
                    throw new ProductInsufficientStockException(item.getProduct().getName());
                });
    }

    public void updateStock(List<CartItem> items) {
        items.forEach(item -> {
            Product product = item.getProduct();
            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
            productRepository.save(product);
        });
    }

    @Transactional
    public Page<ProductResponse> getProducts(
            ProductFilter filter,
            Pageable pageable) {

        Specification<Product> specification =
                Specification.where(ProductSpecification.hasName(filter.name()))
                        .and(ProductSpecification.hasBrand(filter.brand()))
                        .and(ProductSpecification.hasMainCategory(filter.mainCategory()))
                        .and(ProductSpecification.hasSubcategory(filter.subcategory()))
                        .and(ProductSpecification.minPrice(filter.minPrice()))
                        .and(ProductSpecification.maxPrice(filter.maxPrice()))
                        .and(ProductSpecification.inStock(filter.inStock()));

        return productRepository.findAll(specification, pageable)
                .map(ProductMapper::toResponse);
    }

    @Transactional
    public void softDeleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
