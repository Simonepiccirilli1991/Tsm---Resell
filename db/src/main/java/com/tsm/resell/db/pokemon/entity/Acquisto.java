package com.tsm.resell.db.pokemon.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@MappedSuperclass //serve per dire a jpa che deve considerare e salvare i seguenti dati.
public abstract class Acquisto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private String codice;
    @Column(nullable = false)
    private String data;
    @Column(nullable = false)
    private Double costo;
    @Column(nullable = false)
    private Integer quantita;
    @Column(nullable = false)
    private Double costoTotale;
    @Column(nullable = false)
    private String acquistoPresso;
}
