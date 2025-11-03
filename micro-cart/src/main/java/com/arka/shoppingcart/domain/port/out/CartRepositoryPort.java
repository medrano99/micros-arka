package com.arka.shoppingcart.domain.port.out;

import com.arka.shoppingcart.domain.model.Cart;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CartRepositoryPort {
    Mono<Cart> findById(String id);
    Mono<Cart> save(Cart cart);
    void update(Cart cart);
    Flux<Cart> findAll();
}
