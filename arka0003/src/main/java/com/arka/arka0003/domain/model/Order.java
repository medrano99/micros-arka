package com.arka.arka0003.domain.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;

@Data
public class Order {

    // Atributos
    private Long id;
    private Customer cliente;
    private LocalDateTime fecha;
    private BigDecimal total;
    private Set<Product> productos;

    // Métodos de negocio
    public BigDecimal calculateTotal() {
        if (productos == null || productos.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return productos.stream()
                .map(Product::getPrecioUnitario)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean isValidOrder() {
        return cliente != null &&
                productos != null &&
                !productos.isEmpty() &&
                total != null &&
                total.compareTo(BigDecimal.ZERO) > 0;
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (!product.isAvailable()) {
            throw new IllegalArgumentException("Product is not available");
        }
        productos.add(product);
        updateTotal();
    }

    public void removeProduct(Product product) {
        productos.remove(product);
        updateTotal();
    }

    private void updateTotal() {
        this.total = calculateTotal();
    }

}