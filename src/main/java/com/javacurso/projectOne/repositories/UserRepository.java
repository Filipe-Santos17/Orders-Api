package com.javacurso.projectOne.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javacurso.projectOne.entities.User;

//<Tipo da entidade, tipo do ID>
public interface UserRepository extends JpaRepository<User, Long> {
    
}
