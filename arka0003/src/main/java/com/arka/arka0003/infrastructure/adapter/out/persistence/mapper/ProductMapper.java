package com.arka.arka0003.infrastructure.adapter.out.persistence.mapper;

import com.arka.arka0003.domain.model.Product;
import com.arka.arka0003.infrastructure.adapter.out.persistence.entity.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class ProductMapper {

    private final CategoryMapper categoryMapper;
    //private final CommentMapper commentMapper;



    public Product toDomain(ProductEntity entity) {
        if (entity == null) {
            return null;
        }

        Product product = new Product();
        product.setId(entity.getProductoId());
        product.setNombre(entity.getNombre());
        product.setDescripcion(entity.getDescripcion());
        product.setCategoria(categoryMapper.toDomain(entity.getCategoria()));
        product.setMarca(entity.getMarca());
        product.setPrecioUnitario(entity.getPrecioUnitario());
        product.setStock(entity.getStock());

        /**
        if (entity.getComentarios() != null) {
            product.setComentarios(
                    entity.getComentarios().stream()
                            .map(commentMapper::toDomain)
                            .toList()
            );
        }
        **/

        return product;
    }

    public ProductEntity toEntity(Product domain) {
        if (domain == null) {
            return null;
        }

        ProductEntity entity = new ProductEntity();
        entity.setProductoId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setDescripcion(domain.getDescripcion());
        entity.setCategoria(categoryMapper.toEntity(domain.getCategoria()));
        entity.setMarca(domain.getMarca());
        entity.setPrecioUnitario(domain.getPrecioUnitario());
        entity.setStock(domain.getStock());

        return entity;
    }
}
