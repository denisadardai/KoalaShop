package com.example.KoalaShop.controller;

import com.example.KoalaShop.dto.request.CartItemRequest;
import com.example.KoalaShop.dto.request.OrderRequest;
import com.example.KoalaShop.dto.response.CartResponse;
import com.example.KoalaShop.dto.response.OrderResponse;
import com.example.KoalaShop.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartResponse> addToCart(@RequestBody CartItemRequest addToCartRequest) {
        CartResponse cartResponse = cartService.addToCart(addToCartRequest);
        return ResponseEntity.ok(cartResponse);
    }

    @PostMapping("/checkout")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse orderResponse = cartService.createOrder(orderRequest);
        return ResponseEntity.ok(orderResponse);
    }

}
