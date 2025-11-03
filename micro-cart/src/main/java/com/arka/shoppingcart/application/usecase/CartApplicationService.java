package com.arka.shoppingcart.application.usecase;

import com.arka.shoppingcart.domain.model.Cart;
import com.arka.shoppingcart.domain.port.in.CartUseCase;
import com.arka.shoppingcart.domain.port.out.CartRepositoryPort;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public class CartApplicationService implements CartUseCase {

    private final CartRepositoryPort repository;

    public CartApplicationService(CartRepositoryPort repository) {
        this.repository = repository;

    }

    @Override
    public Mono<Cart> crateCart(Cart cart) {
        cart.setUserId("1");
        cart.initializer();
        return repository.save(cart);
    }

    @Override
    public void updateCart(Cart cart) {
        repository.save(cart);

    }

    @Override
    public Mono<Cart> getCartById(String id) {
        return null;
    }

    @Override
    public Flux<Cart> getAllCarts() {
        return repository.findAll();
    }
}
