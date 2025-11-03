package com.arka.shoppingcart.infrastructure.adapter.out.persistence.mapper;

import com.arka.shoppingcart.domain.model.Cart;
import com.arka.shoppingcart.infrastructure.adapter.out.persistence.document.CartDocument;
import org.springframework.stereotype.Component;

@Component
public class CartMapper {

    public Cart toDomain(CartDocument document) {
        if (document == null) {
            return null;
        }

        Cart cart = new Cart();
        cart.setId(document.getId());
        cart.setUserId(document.getUserId());
        cart.setStatus(document.getStatus());

        return cart;
    }

    public CartDocument toDocument(Cart cart) {
        if (cart == null) {
            return null;
        }

        CartDocument document = new CartDocument();
        document.setId(cart.getId());
        document.setUserId(cart.getUserId());
        document.setStatus(cart.getStatus());

        return document;
    }
}
