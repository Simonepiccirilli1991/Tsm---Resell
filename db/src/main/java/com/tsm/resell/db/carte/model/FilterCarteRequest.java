package com.tsm.resell.db.carte.model;

import com.tsm.resell.db.inventario.util.GenereProdotto;

import java.time.LocalDateTime;

public record FilterCarteRequest(String trxId, String nome, GenereProdotto genereProdotto,
                                 LocalDateTime dataStart, LocalDateTime dataEnd,
                                 Double prezzoStart,Double prezzoEnd) {
}
