package com.arka.arka0003.domain.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Cart {
    private Long id;
    private Customer cliente;
    private LocalDateTime fechaCreacion;
    private String estado;

    // Métodos de negocio
    public boolean isAbandoned() {
        return "ABANDONED".equals(estado);
    }

    public boolean isActive() {
        return "ACTIVE".equals(estado);
    }

    public void abandon() {
        this.estado = "ABANDONED";
    }

    public void activate() {
        this.estado = "ACTIVE";
    }
}