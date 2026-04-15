package com.javacurso.projectOne.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javacurso.projectOne.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
    
}
