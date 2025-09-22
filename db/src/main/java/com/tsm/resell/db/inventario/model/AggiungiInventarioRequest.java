package com.tsm.resell.db.inventario.model;

import com.tsm.resell.db.inventario.util.GenereProdotto;
import com.tsm.resell.db.inventario.util.TipoProdotto;

public record AggiungiInventarioRequest(String nomeAcquisto, String codiceProdotto, Integer quantitaAcquistata,
                                        GenereProdotto genereProdotto, TipoProdotto tipoProdotto, String idTransazioneAcquisto) {
}
