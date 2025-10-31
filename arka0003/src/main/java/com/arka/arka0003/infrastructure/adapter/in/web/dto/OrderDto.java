package com.arka.arka0003.infrastructure.adapter.in.web.dto;

import lombok.Data;

@Data
public class OrderDto {
    // Atributos
    private Long id;
    private Long customerId;
    private String date;
    private String total;
    private Long[] productIds;

}
