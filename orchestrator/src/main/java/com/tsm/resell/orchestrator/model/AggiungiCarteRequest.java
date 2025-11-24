package com.tsm.resell.orchestrator.model;

import com.tsm.resell.orchestrator.util.TipoGiocoCarte;
import com.tsm.resell.orchestrator.util.TipoProdotto;
import lombok.NonNull;
import java.time.LocalDateTime;

public record AggiungiCarteRequest(String nome, LocalDateTime dataAcquisto, Boolean boxSealed, String codice,
        TipoGiocoCarte tipoGiocoCarte, Boolean cartaSingola, Boolean cartaGradata,
        String valoreGradazione, String enteGradazione, TipoProdotto tipoProdotto,
        Integer quantita, Double prezzoSingolo, String acquistatoPresso, String espansione) {
}
