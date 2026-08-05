package com.example.KoalaShop;

import com.example.KoalaShop.entity.*;
import com.example.KoalaShop.repository.CategoryRepository;
import com.example.KoalaShop.repository.ProductRepository;
import com.example.KoalaShop.specification.ProductSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ProductSpecificationTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private Product campusSneakers;
    private Product nikeAirMax;
    private Product winterJacket;

    @BeforeEach
    void setUp() {

        Category menFootwear = createCategory(
                MainCategory.MEN,
                Subcategory.FOOTWEAR);

        Category womenClothing = createCategory(
                MainCategory.WOMEN,
                Subcategory.CLOTHING);

        campusSneakers = saveProduct(
                "Campus Sneakers",
                Brand.ADIDAS,
                "450",
                15,
                menFootwear);

        nikeAirMax = saveProduct(
                "Nike Air Max",
                Brand.NIKE,
                "650",
                20,
                menFootwear);

        saveProduct(
                "Summer Dress",
                Brand.ZARA,
                "250",
                8,
                womenClothing);

        winterJacket = saveProduct(
                "Winter Jacket",
                Brand.THE_NORTH_FACE,
                "1200",
                0,
                womenClothing);
    }

    @Test
    @DisplayName("Should filter products by brand")
    void shouldFilterByBrand() {

        // Act
        List<Product> products =
                productRepository.findAll(
                        ProductSpecification.hasBrand(Brand.ADIDAS));

        // Assert
        assertEquals(1, products.size());
        assertEquals(campusSneakers.getId(), products.getFirst().getId());
    }

    @Test
    void shouldFilterByName() {

        List<Product> products =
                productRepository.findAll(
                        ProductSpecification.hasName("campus"));

        assertEquals(1, products.size());
        assertEquals(campusSneakers.getId(), products.getFirst().getId());
    }

    @Test
    void shouldFilterByMainCategory() {

        List<Product> products =
                productRepository.findAll(
                        ProductSpecification.hasMainCategory(MainCategory.MEN));

        assertEquals(2, products.size());

        assertTrue(products.stream()
                .allMatch(product ->
                        product.getCategory().getMainCategory() == MainCategory.MEN));
    }

    @Test
    void shouldFilterBySubcategory() {

        List<Product> products =
                productRepository.findAll(
                        ProductSpecification.hasSubcategory(Subcategory.FOOTWEAR));

        assertEquals(2, products.size());

        assertTrue(products.stream()
                .allMatch(product ->
                        product.getCategory().getSubcategory() == Subcategory.FOOTWEAR));
    }

    @Test
    void shouldFilterByMainCategoryAndSubcategory() {

        var specification = Specification
                .where(ProductSpecification.hasMainCategory(MainCategory.MEN))
                .and(ProductSpecification.hasSubcategory(Subcategory.FOOTWEAR));

        List<Product> products = productRepository.findAll(specification);

        assertEquals(2, products.size());

        assertTrue(products.stream().allMatch(product ->
                product.getCategory().getMainCategory() == MainCategory.MEN &&
                        product.getCategory().getSubcategory() == Subcategory.FOOTWEAR));
    }

    @Test
    void shouldFilterByBrandAndCategory() {

        var specification = Specification
                .where(ProductSpecification.hasBrand(Brand.NIKE))
                .and(ProductSpecification.hasMainCategory(MainCategory.MEN))
                .and(ProductSpecification.hasSubcategory(Subcategory.FOOTWEAR));

        List<Product> products = productRepository.findAll(specification);

        assertEquals(1, products.size());
        assertEquals("Nike Air Max", products.getFirst().getName());
    }

    @Test
    void shouldFilterByMinimumPrice() {

        List<Product> products =
                productRepository.findAll(
                        ProductSpecification.minPrice(new BigDecimal("500")));

        assertEquals(2, products.size());

        assertTrue(products.stream()
                .allMatch(product ->
                        product.getPrice().compareTo(new BigDecimal("500")) >= 0));
    }

    @Test
    void shouldFilterByMaximumPrice() {

        List<Product> products =
                productRepository.findAll(
                        ProductSpecification.maxPrice(new BigDecimal("500")));

        assertEquals(2, products.size());

        assertTrue(products.stream()
                .allMatch(product ->
                        product.getPrice().compareTo(new BigDecimal("500")) <= 0));
    }

    @Test
    void shouldFilterByPriceRangeAndStock() {

        var specification = Specification
                .where(ProductSpecification.minPrice(new BigDecimal("300")))
                .and(ProductSpecification.maxPrice(new BigDecimal("700")))
                .and(ProductSpecification.inStock(true));

        List<Product> products = productRepository.findAll(specification);

        assertEquals(2, products.size());

        assertTrue(products.stream().allMatch(product ->
                product.getPrice().compareTo(new BigDecimal("300")) >= 0 &&
                        product.getPrice().compareTo(new BigDecimal("700")) <= 0 &&
                        product.getStockQuantity() > 0));
    }

    @Test
    void shouldReturnOnlyProductsInStock() {

        List<Product> products =
                productRepository.findAll(
                        ProductSpecification.inStock(true));

        assertEquals(3, products.size());

        assertTrue(products.stream()
                .allMatch(product -> product.getStockQuantity() > 0));
    }

    @Test
    void shouldReturnOnlyProductsOutOfStock() {

        List<Product> products =
                productRepository.findAll(
                        ProductSpecification.inStock(false));

        assertEquals(1, products.size());
        assertEquals(winterJacket.getId(), products.getFirst().getId());
    }

    @Test
    void shouldCombineSpecifications() {

        var specification = ProductSpecification
                .hasMainCategory(MainCategory.MEN)
                .and(ProductSpecification.hasSubcategory(Subcategory.FOOTWEAR))
                .and(ProductSpecification.minPrice(new BigDecimal("500")));

        List<Product> products =
                productRepository.findAll(specification);

        assertEquals(1, products.size());
        assertEquals(nikeAirMax.getId(), products.getFirst().getId());
    }

    @Test
    void shouldFilterUsingAllCriteria() {

        var specification = Specification
                .where(ProductSpecification.hasName("Nike"))
                .and(ProductSpecification.hasBrand(Brand.NIKE))
                .and(ProductSpecification.hasMainCategory(MainCategory.MEN))
                .and(ProductSpecification.hasSubcategory(Subcategory.FOOTWEAR))
                .and(ProductSpecification.minPrice(new BigDecimal("500")))
                .and(ProductSpecification.maxPrice(new BigDecimal("700")))
                .and(ProductSpecification.inStock(true));

        List<Product> products = productRepository.findAll(specification);

        assertEquals(1, products.size());

        Product product = products.getFirst();

        assertEquals("Nike Air Max", product.getName());
        assertEquals(Brand.NIKE, product.getBrand());
        assertEquals(MainCategory.MEN, product.getCategory().getMainCategory());
        assertEquals(Subcategory.FOOTWEAR, product.getCategory().getSubcategory());
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsMatch() {

        var specification = Specification
                .where(ProductSpecification.hasBrand(Brand.ADIDAS))
                .and(ProductSpecification.hasMainCategory(MainCategory.WOMEN));

        List<Product> products = productRepository.findAll(specification);

        assertTrue(products.isEmpty());
    }

    @Test
    void shouldReturnAllProductsWhenAllFiltersAreNull() {

        var specification = Specification
                .where(ProductSpecification.hasName(null))
                .and(ProductSpecification.hasBrand(null))
                .and(ProductSpecification.hasMainCategory(null))
                .and(ProductSpecification.hasSubcategory(null))
                .and(ProductSpecification.minPrice(null))
                .and(ProductSpecification.maxPrice(null))
                .and(ProductSpecification.inStock(null));

        List<Product> products = productRepository.findAll(specification);

        assertEquals(4, products.size());
    }

    private Category createCategory(MainCategory mainCategory,
                                    Subcategory subcategory) {

        return categoryRepository.save(
                Category.builder()
                        .mainCategory(mainCategory)
                        .subcategory(subcategory)
                        .build());
    }

    private Product saveProduct(String name,
                                Brand brand,
                                String price,
                                Integer stock,
                                Category category) {

        return productRepository.save(
                Product.builder()
                        .name(name)
                        .description("Test product")
                        .price(new BigDecimal(price))
                        .currency(PriceCurrency.USD)
                        .stockQuantity(stock)
                        .sku(name.toUpperCase().replace(" ", "-"))
                        .active(true)
                        .weight(BigDecimal.ONE)
                        .unitOfMeasure("pcs")
                        .imageUrl("image.jpg")
                        .brand(brand)
                        .category(category)
                        .build());
    }
}