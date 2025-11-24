package com.tsm.resell.frontend.model;

import com.tsm.resell.frontend.util.GenereProdotto;
import java.time.LocalDateTime;

public record RetriveInventaroRequest(String nome, GenereProdotto genereProdotto, Double prezzoStart, Double prezzoEnd,
        LocalDateTime dataStart, LocalDateTime dataEnd) {
}
