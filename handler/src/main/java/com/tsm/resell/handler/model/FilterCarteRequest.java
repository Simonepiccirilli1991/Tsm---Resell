package com.tsm.resell.handler.model;

import com.tsm.resell.handler.util.GenereProdotto;
import java.time.LocalDateTime;

public record FilterCarteRequest(String trxId, String nome, GenereProdotto genereProdotto,
        LocalDateTime dataStart, LocalDateTime dataEnd,
        Double prezzoStart, Double prezzoEnd) {
}
