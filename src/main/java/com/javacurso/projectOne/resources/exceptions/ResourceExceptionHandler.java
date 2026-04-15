package com.javacurso.projectOne.resources.exceptions;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.javacurso.projectOne.services.exceptions.DatabaseException;
import com.javacurso.projectOne.services.exceptions.NotFoundException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class ResourceExceptionHandler {
    
    @ExceptionHandler(NotFoundException.class) //Intercepta todas as exceções do NotFoundExcpetion
    public ResponseEntity <StandardError> resourceNotFond (NotFoundException e, HttpServletRequest request) {
        String error = "Not Found resource";
        HttpStatus status = HttpStatus.NOT_FOUND;

        StandardError sError = new StandardError(
            Instant.now(), status.value(), error, e.getMessage(), request.getRequestURI()
        );

        return ResponseEntity.status(status).body(sError);
    }

    @ExceptionHandler(DatabaseException.class) //Intercepta todas as exceções do NotFoundExcpetion
    public ResponseEntity <StandardError> database (DatabaseException e, HttpServletRequest request) {
        String error = "Database resource";
        HttpStatus status = HttpStatus.BAD_REQUEST;

        StandardError sError = new StandardError(
            Instant.now(), status.value(), error, e.getMessage(), request.getRequestURI()
        );

        return ResponseEntity.status(status).body(sError);
    }
}
