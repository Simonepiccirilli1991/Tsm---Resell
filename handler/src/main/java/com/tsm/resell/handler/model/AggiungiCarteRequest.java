package com.tsm.resell.handler.model;

import com.tsm.resell.handler.util.TipoGiocoCarte;
import com.tsm.resell.handler.util.TipoProdotto;
import java.time.LocalDateTime;

public record AggiungiCarteRequest(String nome, LocalDateTime dataAcquisto, Boolean boxSealed, String codice,
        TipoGiocoCarte tipoGiocoCarte, Boolean cartaSingola, Boolean cartaGradata,
        String valoreGradazione, String enteGradazione, TipoProdotto tipoProdotto,
        Integer quantita, Double prezzoSingolo, String acquistatoPresso, String espansione) {
}
