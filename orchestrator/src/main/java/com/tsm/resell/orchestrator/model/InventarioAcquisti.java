package com.tsm.resell.orchestrator.model;

import lombok.Data;
import java.util.Set;

@Data
public class InventarioAcquisti {
    private Long id;
    private String nomeAcquisto;
    private String codiceProdotto;
    private Integer quantitaAcquistata;
    private Integer quantitaVenduta;
    private Integer quantitaDisponbile;
    private String genereProdotto;
    private String tipoProdotto;
    private Set<String> idTransazioniAcquisti;
}
