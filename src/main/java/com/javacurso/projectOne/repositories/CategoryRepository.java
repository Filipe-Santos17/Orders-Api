package com.javacurso.projectOne.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javacurso.projectOne.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    
}
