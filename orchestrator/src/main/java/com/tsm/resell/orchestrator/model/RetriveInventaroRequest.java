package com.tsm.resell.orchestrator.model;

import com.tsm.resell.orchestrator.util.GenereProdotto;
import java.time.LocalDateTime;

public record RetriveInventaroRequest(String nome, GenereProdotto genereProdotto, Double prezzoStart, Double prezzoEnd,
        LocalDateTime dataStart, LocalDateTime dataEnd) {
}
