package com.arka.arka0003.infrastructure.adapter.out.persistence.repository;

import com.arka.arka0003.infrastructure.adapter.out.persistence.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryJpaRepository extends JpaRepository<CategoryEntity, Long> {
}