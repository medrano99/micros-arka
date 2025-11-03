/**
package com.arka.shoppingcart.application.usecase;

import com.arka.shoppingcart.domain.model.Item;
import com.arka.shoppingcart.domain.port.in.ItemUseCase;
import com.arka.shoppingcart.domain.port.out.ItemRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ItemApplicationService implements ItemUseCase {

    private final ItemRepositoryPort itemRepository;
    @Override
    public List<Item> getAllItems() {
        return List.of();
    }

    @Override
    public Item getItemById(Long id) {
        return null;
    }
}
**/