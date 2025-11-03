package com.arka.shoppingcart.infrastructure.adapter.in.web;

import com.arka.shoppingcart.application.usecase.CartApplicationService;
import com.arka.shoppingcart.domain.model.Cart;
import com.arka.shoppingcart.domain.port.in.CartUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartUseCase cartUseCase;

    @GetMapping()
    public Flux<Cart> getCarts() {
        return cartUseCase.getAllCarts();
    }

    @GetMapping("/{idCart}")
    public Mono<Cart> getCartsById(@PathVariable String idCart) {
        return cartUseCase.getCartById(idCart);
    }

    @PostMapping()
    public Mono<Cart> createCart(@RequestBody Cart cart) {
        return cartUseCase.crateCart(cart);
    }

}
