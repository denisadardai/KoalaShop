package com.example.KoalaShop.service;

import com.example.KoalaShop.dto.request.CartItemRequest;
import com.example.KoalaShop.dto.request.OrderRequest;
import com.example.KoalaShop.dto.response.CartResponse;
import com.example.KoalaShop.dto.response.OrderResponse;
import com.example.KoalaShop.entity.*;
import com.example.KoalaShop.exception.ProductNotFoundException;
import com.example.KoalaShop.mapper.AddressMapper;
import com.example.KoalaShop.mapper.CartMapper;
import com.example.KoalaShop.mapper.OrderMapper;
import com.example.KoalaShop.repository.AddressRepository;
import com.example.KoalaShop.repository.CartRepository;
import com.example.KoalaShop.repository.OrderRepository;
import com.example.KoalaShop.repository.ProductRepository;
import com.example.KoalaShop.util.CurrentUserProvider;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final OrderRepository orderRepository;
    private final AddressRepository addressRepository;
    private final CurrentUserProvider currentUserProvider;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final ProductService productService;

    @Transactional
    public CartResponse addToCart(CartItemRequest request) {

        User user = currentUserProvider.getCurrentUserEntity();

        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    Cart newCart = Cart.builder()
                            .user(user)
                            .build();
                    return cartRepository.save(newCart);
                });

        Product product = productRepository.findById(request.productId())
                .orElseThrow(ProductNotFoundException::new);

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + request.quantity());
        } else {
            CartItem item = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(request.quantity())
                    .build();

            cart.getItems().add(item);
        }

        return CartMapper.toResponse(cart);
    }

    public Cart getCurrentCart(User currentUser) {
        return cartRepository.findByUserId(currentUser.getId()).orElse(null);
    }

    public void clear(Cart cart) {
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest) {
        User currentUser = currentUserProvider.getCurrentUserEntity();
        Cart cart = getCurrentCart(currentUser);

        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        productService.validateStock(cart.getItems());
        productService.updateStock(cart.getItems());

        Order order = new Order();
        order.setUser(currentUser);
        Address shippingAddress = AddressMapper.toEntity(orderRequest.shippingAddress(), currentUser);

        order.setShippingAddress(shippingAddress);
        order.setOrderNumber(generateOrderNumber());

        List<OrderItem> orderItems = cart.getItems().stream()
                .map(this::toOrderItem)
                .toList();

        order.setShippingCost(orderRequest.shippingCost()); // Example shipping cost
        order.setDiscount(orderRequest.discount()); // Example discount
        order.setOrderItems(orderItems);
        order.setStatus(OrderStatus.NEW);
        order.setPlacedAt(java.time.Instant.now());

        calculateTotal(order);

        addressRepository.save(shippingAddress);
        orderRepository.save(order);
        log.info("Order created successfully with order number: {}", order.getOrderNumber());
        clear(cart);

        return OrderMapper.toResponse(order);
    }

    private OrderItem toOrderItem(CartItem cartItem) {
        Product product = cartItem.getProduct();
        OrderItem orderItem = new OrderItem();
        orderItem.setProduct(product);
        orderItem.setQuantity(cartItem.getQuantity());
        orderItem.setUnitPrice(product.getPrice());

        orderItem.setCategoryName(product.getCategory().getMainCategory().getDisplayName());
        orderItem.setSubcategoryName(product.getCategory().getSubcategory().getDisplayName());
        orderItem.setBrandName(product.getBrand().getDisplayName());
        orderItem.setSubtotal(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
        return orderItem;
    }

    private void calculateTotal(Order order) {
        order.setSubtotal(order.getOrderItems().stream().map(OrderItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add));
        order.setTotal(order.getSubtotal().add(order.getShippingCost()).subtract(order.getDiscount()));
    }

    private String generateOrderNumber() {
        Long orderNumber = orderRepository.getNextOrderNumber();
        return "ORD-" + orderNumber;
    }
}
