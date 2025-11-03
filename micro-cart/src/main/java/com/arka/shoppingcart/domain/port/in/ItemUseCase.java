package com.arka.shoppingcart.domain.port.in;

import com.arka.shoppingcart.domain.model.Item;

import java.util.List;

public interface ItemUseCase {
    List<Item> getAllItems();
    Item getItemById(Long id);
}
