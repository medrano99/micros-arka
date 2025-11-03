package com.arka.cotizador.domain.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class CotizacionResponse {
    private String cotizacionId;
    private String clienteId;
    private List<ItemCotizado> items;
    private BigDecimal totalCotizacion;
    private LocalDateTime fechaCotizacion;
    private LocalDateTime fechaVencimiento;
    private String estado;

    public CotizacionResponse(String cotizacionId, String clienteId, List<ItemCotizado> items, BigDecimal totalCotizacion) {
        this.cotizacionId = cotizacionId;
        this.clienteId = clienteId;
        this.items = items;
        this.totalCotizacion = totalCotizacion;
        this.fechaCotizacion = LocalDateTime.now();
        this.fechaVencimiento = LocalDateTime.now().plusDays(30);
        this.estado = "ACTIVA";
    }

}