package com.arka.shoppingcart.domain.port.in;

import com.arka.shoppingcart.domain.model.Cart;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CartUseCase {
    Mono<Cart> crateCart(Cart cart);
    void updateCart(Cart cart);
    Mono<Cart> getCartById(String id);
    Flux<Cart> getAllCarts();
}
