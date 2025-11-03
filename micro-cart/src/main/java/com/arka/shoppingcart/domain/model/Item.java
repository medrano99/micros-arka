package com.arka.shoppingcart.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Item {
    private Long id;
    private String nombre;
    private String descripcion;
    private Long categoriaId;
    private String marca;
    private BigDecimal precioUnitario;
    private Integer stock;

}
