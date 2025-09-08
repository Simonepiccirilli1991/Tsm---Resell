package com.tsm.resell.db.pokemon.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

public sealed interface AcquistoPokemon permits AcquistoPokemonBoxRequest, AcquistoPokemonCardRequest {



    String nome();
    String codice();
    LocalDateTime data();
    Double costo();
    Integer quantita();
    String acquistoPresso();
}
