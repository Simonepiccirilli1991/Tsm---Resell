package com.tsm.resell.db.carte.exception;

import lombok.Data;

@Data
public class CarteException extends RuntimeException{

    private String message;
    private String error;


    public CarteException(String message, String error) {
        this.message = message;
        this.error = error;
    }
}
