package com.arka.shoppingcart.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class Order {
    private Long id;
    private Long customerId;
    private String date;
    private String total;
    private Long[] productIds;
}
