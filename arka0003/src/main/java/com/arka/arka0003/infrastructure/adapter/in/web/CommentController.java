package com.arka.arka0003.infrastructure.adapter.in.web;

import com.arka.arka0003.domain.port.in.CommentUseCase;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.CommentDto;
import com.arka.arka0003.infrastructure.adapter.in.web.mapper.CommentWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("comentarios")
@RequiredArgsConstructor
public class CommentController {

    private final CommentUseCase commentUseCase;
    private final CommentWebMapper mapper;

    @GetMapping("/producto/{idProduct}")
    public ResponseEntity<List<CommentDto>> getCommentsByIdProducts(
            @PathVariable Long idProduct) {
        List<CommentDto> comments = mapper
                .toDtoList(commentUseCase.getCommentsByProductId(idProduct));
        return ResponseEntity.ok(comments);
    }

    @PostMapping("producto/{idProduct}")
    public ResponseEntity<CommentDto> createComment(
            @PathVariable Long idProduct,
            @RequestBody CommentDto commentDto) {
        CommentDto createdComment = mapper
                .toDto(commentUseCase.createCommentForProductId(idProduct, mapper.toDomain(commentDto)));
        return ResponseEntity.ok(createdComment);
    }
}
