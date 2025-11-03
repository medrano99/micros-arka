package com.arka.arka0003.infrastructure.adapter.out.persistence.repository;

import com.arka.arka0003.infrastructure.adapter.out.persistence.entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommentJpaRepository extends JpaRepository<CommentEntity, Long> {

    @Query("SELECT c FROM CommentEntity c WHERE c.producto.id = :productId")
    List<CommentEntity> findCommentsByProductId(@Param("productId") Long productId);

}
