package com.javacurso.projectOne.services.exceptions;

public class NotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1;

    public NotFoundException(Object id){
        super("Resource not found exception " + id);
    }
}
