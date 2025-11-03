package com.arka.arka0003.domain.port.out;

import com.arka.arka0003.domain.model.Comment;

import java.util.List;
import java.util.Optional;

public interface CommentRepositoryPort {
    List<Comment> findAll();
    Optional <Comment> findById(Long id);
    Comment save(Comment comment);
    void deleteById(Long id);
    boolean existsById(Long id);
    List<Comment> findByProductId(Long productId);

}
