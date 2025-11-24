package com.tsm.resell.handler.model;

import com.tsm.resell.handler.util.GenereProdotto;
import java.time.LocalDateTime;

public record RetriveInventaroRequest(String nome, GenereProdotto genereProdotto, Double prezzoStart, Double prezzoEnd,
        LocalDateTime dataStart, LocalDateTime dataEnd) {
}
