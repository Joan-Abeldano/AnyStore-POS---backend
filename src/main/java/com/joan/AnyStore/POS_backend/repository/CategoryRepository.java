package com.joan.AnyStore.POS_backend.repository;

import com.joan.AnyStore.POS_backend.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
