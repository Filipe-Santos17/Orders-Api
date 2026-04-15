package com.javacurso.projectOne.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.javacurso.projectOne.entities.User;
import com.javacurso.projectOne.repositories.UserRepository;
import com.javacurso.projectOne.services.exceptions.DatabaseException;
import com.javacurso.projectOne.services.exceptions.NotFoundException;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UserService {
    @Autowired
    private UserRepository repository;

    public List<User> findAll(){
        return repository.findAll();
    }

    public User findById(Long id){
        Optional<User> user = repository.findById(id); //getReferenceById - lançca exceção EntityNotFoundException

        return user.orElseThrow(() -> new NotFoundException(id));
    }

    public User insert(User user){
        return repository.save(user);
    }

    public void delete(Long id){
        try{
            repository.deleteById(id);
        } catch(EmptyResultDataAccessException e){ //RuntimeException e - para saber qual o tipo de erro que ocorre
            throw new NotFoundException(id);
        } catch (DataIntegrityViolationException e){
            throw new DatabaseException(e.getMessage());
        }
    }

    public User updateById(Long id, User user){
        try{
            User entity = repository.getReferenceById(id);
            
            updateData(entity, user);
            
            return repository.save(entity);
        } catch(EntityNotFoundException e){
            throw new NotFoundException(id);
        }
    }

    private void updateData(User entity, User newUser){
        entity.setEmail(newUser.getEmail());
        entity.setName(newUser.getName());
        entity.setPhone(newUser.getPhone());
    }
}
