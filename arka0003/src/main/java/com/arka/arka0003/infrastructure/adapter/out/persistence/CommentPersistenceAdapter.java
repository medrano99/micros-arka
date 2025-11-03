package com.arka.arka0003.infrastructure.adapter.out.persistence;

import com.arka.arka0003.domain.model.Comment;

import com.arka.arka0003.domain.port.out.CommentRepositoryPort;
import com.arka.arka0003.infrastructure.adapter.out.persistence.entity.CommentEntity;
import com.arka.arka0003.infrastructure.adapter.out.persistence.mapper.CommentMapper;
import com.arka.arka0003.infrastructure.adapter.out.persistence.repository.CommentJpaRepository;
import com.arka.arka0003.infrastructure.adapter.out.persistence.repository.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class CommentPersistenceAdapter implements CommentRepositoryPort {

    private final CommentJpaRepository jpaRepository;
    private final CommentMapper mapper;

    @Override
    public List<Comment> findAll() {
        return List.of();
    }

    @Override
    public Optional<Comment> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Comment save(Comment comment) {
        CommentEntity newComment = mapper.toEntity(comment);
        CommentEntity savedEntity = jpaRepository.save(newComment);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return false;
    }

    @Override
    public List<Comment> findByProductId(Long productId) {
        List<CommentEntity> comments  = jpaRepository.findCommentsByProductId(productId);
        return mapper.toDomainList(comments);
    }


}
