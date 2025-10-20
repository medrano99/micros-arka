package com.arka.cotizador.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.Duration;

@RestController
@RequestMapping("/")
public class CotizadorReactiveController {

    @Value("${server.port}")
    private String port;

    @GetMapping
    public Mono<String> home() {
        return Mono.just("Arca Cotizador Service - Reactive with WebFlux!")
                .delayElement(Duration.ofMillis(100)); // Simula procesamiento asíncrono
    }

    @GetMapping("/health")
    public Mono<String> health() {
        return Mono.fromCallable(() -> {
            try {
                String hostName = InetAddress.getLocalHost().getHostName();
                return String.format("Cotizador Service is UP! Running on %s:%s (Reactive)", hostName, port);
            } catch (UnknownHostException e) {
                return "Cotizador Service is UP! (Reactive)";
            }
        });
    }
}
