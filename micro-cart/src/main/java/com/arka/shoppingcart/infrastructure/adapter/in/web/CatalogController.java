package com.arka.shoppingcart.infrastructure.adapter.in.web;

import com.arka.shoppingcart.domain.model.Item;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/catalogo")
public class CatalogController {

    @GetMapping("/items")
    public Flux<Item> getItems() {
        WebClient client = WebClient.create("http://localhost:8080");
        return  client.get()
                .uri("/productos")
                .retrieve()
                .bodyToFlux(Item.class);
        }
}
