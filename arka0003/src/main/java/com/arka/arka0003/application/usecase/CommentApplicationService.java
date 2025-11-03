package com.arka.arka0003.application.usecase;


import com.arka.arka0003.domain.model.Comment;
import com.arka.arka0003.domain.model.Product;
import com.arka.arka0003.domain.port.in.CommentUseCase;
import com.arka.arka0003.domain.port.out.CommentRepositoryPort;
import com.arka.arka0003.domain.port.out.ProductRepositoryPort;


import java.util.List;

public class CommentApplicationService implements CommentUseCase {

    private final ProductRepositoryPort productRepository;
    private final CommentRepositoryPort commentRepository;


    public CommentApplicationService(CommentRepositoryPort commentRepository,
                                     ProductRepositoryPort productRepository) {
        this.commentRepository = commentRepository;
        this.productRepository = productRepository;
    }
    @Override
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    @Override
    public Comment getCommentById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found with id: " + id));
    }

    @Override
    public Comment createComment(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public Comment updateComment(Long id, Comment comment) {
        if (!commentRepository.existsById(id)) {
            throw new RuntimeException("Comment not found with id: " + id);
        }
        comment.setId(id);
        return commentRepository.save(comment);
    }

    @Override
    public void deleteComment(Long id) {
        if (!commentRepository.existsById(id)) {
            throw new RuntimeException("Comment not found with id: " + id);
        }
        commentRepository.deleteById(id);
    }

    @Override
    public List<Comment> getCommentsByProductId(Long productId) {
        return commentRepository.findByProductId(productId);
    }

    @Override
    public Comment createCommentForProductId(Long productId, Comment comment) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
        comment.setProduct(product);
        return commentRepository.save(comment);
    }
}
