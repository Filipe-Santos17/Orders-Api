package com.javacurso.projectOne.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javacurso.projectOne.entities.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
}
