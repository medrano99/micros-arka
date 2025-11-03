package com.arka.cotizador.domain.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class CotizacionRequest {
    private String clienteId;
    private List<ItemCotizacion> items;
    private LocalDateTime fechaSolicitud;

    public CotizacionRequest(String clienteId, List<ItemCotizacion> items) {
        this.clienteId = clienteId;
        this.items = items;
        this.fechaSolicitud = LocalDateTime.now();
    }


}