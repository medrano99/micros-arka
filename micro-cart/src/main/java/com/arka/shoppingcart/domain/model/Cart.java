package com.arka.shoppingcart.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Cart {
    private String id;
    private String userId;
    private String status;

    // Business methods
    public void initializer() {
        this.status = "INITIALIZED";
    }

    public void abandoned() {
        this.status = "ABANDONED";
    }

    public void finalized() {
        this.status = "FINALIZED";
    }
}
