package com.example.KoalaShop.dto.request;

public record AddProductRequest(ProductRequest productRequest,
                                CategoryRequest  categoryRequest,
                                BrandRequest brandRequest){
}
