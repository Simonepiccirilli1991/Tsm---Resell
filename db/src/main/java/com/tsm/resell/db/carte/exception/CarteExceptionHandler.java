package com.tsm.resell.db.carte.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CarteExceptionHandler {

    @ExceptionHandler(CarteException.class)
    public ResponseEntity<CarteException> exceptHandler(CarteException e){
        return ResponseEntity.internalServerError().body(e);
    }
}
