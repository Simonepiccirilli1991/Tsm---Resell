package com.tsm.resell.db.pokemon.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "acquisto_pokemon_box")
public class AcquistoPokemonBox  extends Acquisto {

    @Column(nullable = false)
    private Boolean sealed;
    @Column(nullable = false)
    private String espansione;
    @Column(nullable = false)
    private Boolean specialSet;
    @Column(nullable = false)
    private String tipoProdotto;
}
