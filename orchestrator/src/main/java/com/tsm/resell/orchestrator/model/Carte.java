package com.tsm.resell.orchestrator.model;

import lombok.Data;

@Data
public class Carte {
    private Integer id;
    private String trxId;
    private String nome;
    private Boolean boxSealed;
    private String tipoProdotto;
    private String codice;
    private String dataAcquisto;
    private String genereProdotto;
    private Boolean cartaSingola;
    private Boolean cartaGradata;
    private String valoreGradazione;
    private String enteGradazione;
    private Integer quantita;
    private Double prezzoSingolo;
    private Double prezzoTotale;
    private String acquistatoPresso;
    private String espansione;
}
