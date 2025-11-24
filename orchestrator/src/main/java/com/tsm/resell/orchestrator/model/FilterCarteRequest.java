package com.tsm.resell.orchestrator.model;

import com.tsm.resell.orchestrator.util.GenereProdotto;
import java.time.LocalDateTime;

public record FilterCarteRequest(String trxId, String nome, GenereProdotto genereProdotto,
        LocalDateTime dataStart, LocalDateTime dataEnd,
        Double prezzoStart, Double prezzoEnd) {
}
