package com.arka.arka0003.infrastructure.adapter.out.persistence.mapper;

import com.arka.arka0003.domain.model.Comment;
import com.arka.arka0003.infrastructure.adapter.out.persistence.entity.CommentEntity;
import com.arka.arka0003.infrastructure.adapter.out.persistence.entity.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class CommentMapper {

    private final ProductMapper productMapper;

    public Comment toDomain(CommentEntity entity){
        if(entity == null){
            return null;
        }

        Comment comment = new Comment();
        comment.setId(entity.getComentarioId());
        comment.setRating(entity.getRating());
        comment.setCreatedAt(entity.getCreatedAt());
        comment.setContent(entity.getContent());

        return comment;
    }

    public CommentEntity toEntity(Comment domain){
        if(domain == null){
            return null;
        }

        CommentEntity entity = new CommentEntity();
        //entity.setComentarioId(domain.getId());

        entity.setRating(domain.getRating());
        entity.setCreatedAt(domain.getCreatedAt());

        ProductEntity product = productMapper.toEntity(domain.getProduct());
        entity.setProducto(product);
        entity.setContent(domain.getContent());

        return entity;
    }

    public List<Comment> toDomainList(List<CommentEntity> entities){
        if(entities == null){
            return List.of();
        }
        return entities.stream()
                .map(this::toDomain)
                .toList();
    }


}
