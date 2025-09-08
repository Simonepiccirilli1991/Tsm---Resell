package com.tsm.resell.db.pokemon.model;

import java.time.LocalDateTime;

public record AcquistoPokemonBoxRequest(String nome, String codice, LocalDateTime data,String acquistoPresso,Double costo,Integer quantita,
                                        boolean sealed, String espansione, Boolean specialSet, String tipoProdotto) implements AcquistoPokemon{
}
