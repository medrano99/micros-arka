package com.arka.arka0003.domain.model;

import lombok.Data;

@Data
public class Category {
    private Long id;
    private String nombre;

    // Métodos de negocio
    public boolean isValidName() {
        return nombre != null && !nombre.trim().isEmpty();
    }

}