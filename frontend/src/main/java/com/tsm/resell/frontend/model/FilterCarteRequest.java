package com.tsm.resell.frontend.model;

import com.tsm.resell.frontend.util.GenereProdotto;
import java.time.LocalDateTime;

public record FilterCarteRequest(String trxId, String nome, GenereProdotto genereProdotto,
        LocalDateTime dataStart, LocalDateTime dataEnd,
        Double prezzoStart, Double prezzoEnd) {
}
