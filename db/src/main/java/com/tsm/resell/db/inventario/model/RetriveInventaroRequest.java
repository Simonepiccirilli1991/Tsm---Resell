package com.tsm.resell.db.inventario.model;

import com.tsm.resell.db.inventario.util.GenereProdotto;

import java.time.LocalDateTime;

public record RetriveInventaroRequest(String nome, GenereProdotto genereProdotto, Double prezzoStart, Double prezzoEnd, LocalDateTime dataStart, LocalDateTime dataEnd) {
}
