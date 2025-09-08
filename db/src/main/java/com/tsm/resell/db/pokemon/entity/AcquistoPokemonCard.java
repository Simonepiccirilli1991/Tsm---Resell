package com.tsm.resell.db.pokemon.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import lombok.Data;

@Data
@Entity(name = "acquisto_pokemon_card")
public class AcquistoPokemonCard  extends Acquisto {

    @Column(nullable = false)
    private Boolean gradata;
    private String casaGradazione;
    private String votoGradazione;
    @Column(nullable = false)
    private String espansione;
    @Column(nullable = false)
    private String codiceCarta;
}
