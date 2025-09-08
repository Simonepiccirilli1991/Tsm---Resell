package com.tsm.resell.db.inventario.model;

import com.tsm.resell.db.inventario.util.GenereProdotto;

public record AggiungiInventarioRequest(String nomeAcquisto, String codiceProdotto, Integer quantitaAcquistata, GenereProdotto genereProdotto) {
}
