package com.arka.arka0003.infrastructure.adapter.in.web.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class CustomerDto {
    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private String pais;
    private String ciudad;

}