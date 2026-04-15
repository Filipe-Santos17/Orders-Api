package com.javacurso.projectOne.resources;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.javacurso.projectOne.entities.User;
import com.javacurso.projectOne.services.UserService;

@RestController
@RequestMapping(value = "/users")
public class UserResource {
    
    @Autowired
    private UserService service;

    @GetMapping
    public ResponseEntity<List<User>> findAll(){
        List <User> listUser = service.findAll();

        return ResponseEntity.ok().body(listUser);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id ){
        User userById = service.findById(id);

        return  ResponseEntity.ok().body(userById);
    }

    @PostMapping
    public ResponseEntity<User> insert(@RequestBody User user ){
        User userInserted = service.insert(user);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{email}")
        .buildAndExpand(userInserted.getEmail()).toUri(); //Url para recuperar o dado que foi inserido

        return  ResponseEntity.created(uri).body(userInserted);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id ){
        service.delete(id);

        return  ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User user){
        user = service.updateById(id, user);

        return  ResponseEntity.ok().body(user);
    }
}
