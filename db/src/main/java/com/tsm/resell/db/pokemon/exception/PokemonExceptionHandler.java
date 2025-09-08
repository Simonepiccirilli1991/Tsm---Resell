package com.tsm.resell.db.pokemon.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class PokemonExceptionHandler {


    @ExceptionHandler(PokemonException.class)
    public ResponseEntity<PokemonException> pokemonHandler(PokemonException e){
        return ResponseEntity.internalServerError().body(e);
    }
}
