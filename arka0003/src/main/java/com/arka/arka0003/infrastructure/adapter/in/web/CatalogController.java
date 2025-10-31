package com.arka.arka0003.infrastructure.adapter.in.web;

import com.arka.arka0003.domain.model.Comment;
import com.arka.arka0003.domain.model.Product;
import com.arka.arka0003.domain.port.in.CommentUseCase;
import com.arka.arka0003.domain.port.in.ProductUseCase;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.CommentDto;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.ProductCatalogDto;
import com.arka.arka0003.infrastructure.adapter.in.web.mapper.CommentWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.arka.arka0003.infrastructure.adapter.in.web.mapper.CatalogWebMapper;

import java.util.List;

@RestController
@RequestMapping("/catalogoproductos")
@RequiredArgsConstructor
public class CatalogController {
    private final ProductUseCase productUseCase;
    private final CatalogWebMapper catalogWebMapper;
    private final CommentUseCase commentUseCase;
    private final CommentWebMapper commentWebMapper;

    @GetMapping()
    public ResponseEntity<List<ProductCatalogDto>> getAllCatalogs() {
        List<ProductCatalogDto> catalogProducts = productUseCase.getAllProducts()
                .stream()
                .map(catalogWebMapper::toDto)
                .toList();
        return ResponseEntity.ok(catalogProducts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductCatalogDto> getProductById(@PathVariable Long id) {
        try {
            ProductCatalogDto productCatalogDto = catalogWebMapper
                    .toDto(productUseCase.getProductById(id));
            return ResponseEntity.ok(productCatalogDto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("{idProduct}/comentarios")
    public ResponseEntity<List<CommentDto>> getCommentsByProductId(@PathVariable Long idProduct) {
        try {

            List <CommentDto> comments =commentWebMapper
                    .toDtoList(commentUseCase.getCommentsByProductId(idProduct));
            return ResponseEntity.ok(comments);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }


    }

    @PostMapping("/{idProduct}/comentarios")
    public ResponseEntity<CommentDto> createComment(@PathVariable Long idProduct, @RequestBody CommentDto newCommentDto) {
        try {
            Comment newComment = commentWebMapper.toDomain(newCommentDto);
            Product product = productUseCase.getProductById(idProduct);
            product.getComentarios().add(newComment);
            productUseCase.updateProduct(idProduct,product);

            Comment savedComment = commentUseCase.createComment(newComment);
            return ResponseEntity.ok(commentWebMapper.toDto(savedComment));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }



}
