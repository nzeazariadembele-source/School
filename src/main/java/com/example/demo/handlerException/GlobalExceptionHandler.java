package com.example.demo.handlerException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.Exception.UserNotFoundException;
import com.example.demo.reponse.ErrorReponse;

public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorReponse> handlerUserNotFoundException(UserNotFoundException ex) {

        ErrorReponse errorReponse = ErrorReponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorReponse);

    }

}
