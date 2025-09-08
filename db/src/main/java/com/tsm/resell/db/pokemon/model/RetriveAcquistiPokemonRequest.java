package com.tsm.resell.db.pokemon.model;

import java.time.LocalDateTime;

public record RetriveAcquistiPokemonRequest(String nomeAcquisto, String codice, Double prezzoStart, Double prezzoEnd, LocalDateTime dataAcqusitStart, LocalDateTime dataAcquistoEnd) {
}
