package com.arka.arka0003.domain.port.in;

import com.arka.arka0003.domain.model.Comment;

import java.util.List;

public interface CommentUseCase {
    List<Comment> getAllComments();
    Comment getCommentById(Long id);
    Comment createComment(Comment comment);
    Comment updateComment(Long id, Comment comment);
    void deleteComment(Long id);
    List<Comment> getCommentsByProductId(Long productId);
    Comment createCommentForProductId(Long productId, Comment comment);
}
