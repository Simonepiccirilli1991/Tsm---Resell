package com.tsm.resell.orchestrator.model;

import java.util.List;

public record FilterCarteResponse(String message, List<Carte> carte) {
}
