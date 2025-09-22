package com.tsm.resell.db.carte.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "carte")
public class Carte {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    // trxId
    @Column(nullable = false,unique = true)
    private String trxId;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private Boolean boxSealed;
    @Column(nullable = false)
    private String tipoProdotto;// singola o box
    @Column(nullable = false)
    private String codice; // codice a barre del prodotto e della carta
    @Column(nullable = false)
    private String dataAcquisto;
    @Column(nullable = false)
    private String genereProdotto;//one piece/ magic/pokemon
    @Column(nullable = false)
    private Boolean cartaSingola;
    @Column(nullable = false)
    private Boolean cartaGradata;
    private String valoreGradazione;
    private String enteGradazione;
    @Column(nullable = false)
    private Integer quantita;
    @Column(nullable = false)
    private Double prezzoSingolo;
    @Column(nullable = false)
    private Double prezzoTotale;
    @Column(nullable = false)
    private String acquistatoPresso;
    @Column(nullable = false)
    private String espansione;

}
