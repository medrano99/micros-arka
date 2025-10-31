package com.arka.arka0003.infrastructure.adapter.in.web.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@Getter
@Setter
public class ProductCatalogDto {

    private Long id;
    private String nombre;
    private String categoria;
    private String marca;
    private BigDecimal precio;

}
