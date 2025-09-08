package com.tsm.resell.db.pokemon.exception;

import lombok.Data;

@Data
public class PokemonException extends RuntimeException{

    private String msg;
    private String error;

    public PokemonException(String msg, String error) {
        this.msg = msg;
        this.error = error;
    }
}
