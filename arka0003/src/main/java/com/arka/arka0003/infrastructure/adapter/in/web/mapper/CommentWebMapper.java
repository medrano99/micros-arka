package com.arka.arka0003.infrastructure.adapter.in.web.mapper;

import com.arka.arka0003.domain.model.Comment;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.CommentDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CommentWebMapper {

    public CommentDto toDto(Comment domain) {
        if (domain == null) {
            return null;
        }

        CommentDto dto = new CommentDto();
        dto.setCalificacion(domain.getRating());
        dto.setFechaCreacion(domain.getCreatedAt());
        dto.setContenido(domain.getContent());

        return dto;

    }

    public List<CommentDto> toDtoList(List<Comment> domainList) {
        if (domainList == null) {
            return List.of();
        }
        return domainList.stream()
                .map(this::toDto)
                .toList();
    }

    public Comment toDomain(CommentDto dto) {
        if (dto == null) {
            return null;
        }

        Comment comment = new Comment();
        comment.setRating(dto.getCalificacion());
        comment.setCreatedAt(dto.getFechaCreacion());
        comment.setContent(dto.getContenido());

        return comment;
    }
}
