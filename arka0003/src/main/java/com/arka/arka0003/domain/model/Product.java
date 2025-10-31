package com.arka.arka0003.domain.model;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class Product {
    private Long id;
    private String nombre;
    private String descripcion;
    private Category categoria;
    private String marca;
    private BigDecimal precioUnitario;
    private Integer stock;
    private List<Comment> comentarios;


    // Métodos de negocio
    public boolean isAvailable() {
        return stock != null && stock > 0;
    }

    public boolean hasValidPrice() {
        return precioUnitario != null && precioUnitario.compareTo(BigDecimal.ZERO) > 0;
    }

    public void updateStock(Integer newStock) {
        if (newStock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        this.stock = newStock;
    }

    public void reduceStock(Integer quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (stock < quantity) {
            throw new IllegalArgumentException("Insufficient stock");
        }
        this.stock -= quantity;
    }

}