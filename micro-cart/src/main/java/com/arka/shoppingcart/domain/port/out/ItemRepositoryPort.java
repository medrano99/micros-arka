package com.arka.shoppingcart.domain.port.out;

import com.arka.shoppingcart.domain.model.Item;

import java.util.List;

public interface ItemRepositoryPort {
    List<Item> findAll();
    Item findById(Long id);
}
