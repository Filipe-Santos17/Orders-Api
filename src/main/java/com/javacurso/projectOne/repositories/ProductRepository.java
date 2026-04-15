package com.javacurso.projectOne.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javacurso.projectOne.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
