package com.arka.arka0003.infrastructure.adapter.in.web.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@Setter
@Getter
public class ProductDto {
    private Long id;
    private String nombre;
    private String descripcion;
    private Long categoriaId;
    private String marca;
    private BigDecimal precioUnitario;
    private Integer stock;
}