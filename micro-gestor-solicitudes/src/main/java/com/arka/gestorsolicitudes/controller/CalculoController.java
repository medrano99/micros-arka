package com.arka.gestorsolicitudes.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Duration;


@RestController
@RequestMapping("/")
public class CalculoController {
    @Value("${server.port}")
    private String port;

    @GetMapping
    public Mono<String> home() {
        return Mono.just("Arca Gestor Service - Reactive with WebFlux!")
                .delayElement(Duration.ofMillis(100)); // Simula procesamiento asíncrono
    }


}
