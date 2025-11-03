package com.arka.shoppingcart.infrastructure.adapter.out.persistence;

import com.arka.shoppingcart.domain.model.Cart;
import com.arka.shoppingcart.domain.port.out.CartRepositoryPort;
import com.arka.shoppingcart.infrastructure.adapter.out.persistence.document.CartDocument;
import com.arka.shoppingcart.infrastructure.adapter.out.persistence.mapper.CartMapper;
import com.arka.shoppingcart.infrastructure.adapter.out.persistence.repository.CartDocumentRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Component
public class CartPersistenceAdapter implements CartRepositoryPort {

    private final CartDocumentRepository repository;
    private final CartMapper mapper;

    public CartPersistenceAdapter(CartDocumentRepository repository, CartMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Cart> findById(String id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Mono<Cart> save(Cart cart) {
        CartDocument newCart = mapper.toDocument(cart);
    return repository.save(newCart).map(mapper::toDomain);
    }

    @Override
    public void update(Cart cart) {

    }

    @Override
    public Flux<Cart> findAll() {
        return repository.findAll().map(mapper::toDomain);
    }


}
