package com.javacurso.projectOne.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javacurso.projectOne.entities.OrderItem;
import com.javacurso.projectOne.services.OrderItemService;

@RestController
@RequestMapping(value = "/orderItems")
public class OrderItemResource {
    
    @Autowired
    private OrderItemService service;

    @GetMapping
    public ResponseEntity<List<OrderItem>> findAll(){
        List <OrderItem> listOrderItem = service.findAll();

        return ResponseEntity.ok().body(listOrderItem);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<OrderItem> findById(@PathVariable Long id ){
        OrderItem orderItemById = service.findById(id);

        return  ResponseEntity.ok().body(orderItemById);
    }
}
