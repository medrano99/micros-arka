package com.arka.arka0003.infrastructure.adapter.in.web;

import com.arka.arka0003.domain.port.in.ProductUseCase;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.ProductCatalogDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.arka.arka0003.infrastructure.adapter.in.web.mapper.CatalogWebMapper;

import java.util.List;

@RestController
@RequestMapping("/catalogo")
@RequiredArgsConstructor
public class CatalogController {
    private final ProductUseCase productUseCase;
    private final CatalogWebMapper mapper;

    @GetMapping()
    public ResponseEntity<List<ProductCatalogDto>> getAllCatalogs() {
        List<ProductCatalogDto> catalogProducts = mapper
                .toDtoList(productUseCase.getAllProducts());
        return ResponseEntity.ok(catalogProducts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductCatalogDto> getProductById(@PathVariable Long id) {
        try {
            ProductCatalogDto productCatalogDto = mapper
                    .toDto(productUseCase.getProductById(id));
            return ResponseEntity.ok(productCatalogDto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
