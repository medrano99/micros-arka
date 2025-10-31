package com.arka.arka0003.infrastructure.adapter.in.web.mapper;

import com.arka.arka0003.domain.model.Product;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.ProductCatalogDto;
import org.springframework.stereotype.Component;

@Component
public class CatalogWebMapper {

    public ProductCatalogDto toDto(Product domain){
        ProductCatalogDto dto = new ProductCatalogDto();
        dto.setId(domain.getId());
        dto.setNombre(domain.getNombre());
        dto.setCategoria(domain.getCategoria().getNombre());
        dto.setMarca(domain.getMarca());
        dto.setPrecio(domain.getPrecioUnitario());
        return dto;
    }
}
