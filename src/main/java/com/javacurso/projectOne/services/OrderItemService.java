package com.javacurso.projectOne.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javacurso.projectOne.entities.OrderItem;
import com.javacurso.projectOne.repositories.OrderItemRepository;

@Service
public class OrderItemService {
    @Autowired
    private OrderItemRepository repository;

    public List<OrderItem> findAll(){
        return repository.findAll();
    }

    public OrderItem findById(Long id){
        return repository.getReferenceById(id);
    }
}
