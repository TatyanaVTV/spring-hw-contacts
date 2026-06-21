package ru.vtv.spring.contacts.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ContactException.class)
    public ResponseEntity<String> handleNotFound(ContactException ex) {
        return ResponseEntity.status(NOT_FOUND).body(ex.getMessage());
    }
}
