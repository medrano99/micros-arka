package com.arka.arka0003.domain.model;

import lombok.Data;

@Data
public class Customer {
    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private String pais;
    private String ciudad;

    // Métodos de negocio
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".");
    }

    public boolean hasCompleteProfile() {
        return nombre != null && !nombre.trim().isEmpty() &&
                email != null && !email.trim().isEmpty() &&
                isValidEmail();
    }


}