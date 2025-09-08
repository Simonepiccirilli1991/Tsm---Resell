package com.tsm.resell.db.pokemon.model;

import java.time.LocalDateTime;

public record AcquistoPokemonCardRequest(String nome, String codice, LocalDateTime data, String acquistoPresso, Double costo, Integer quantita,
                                         Boolean gradata,String casaGradazione,String votoGradazione,String espansione,String codiceCarta) implements AcquistoPokemon{
}
