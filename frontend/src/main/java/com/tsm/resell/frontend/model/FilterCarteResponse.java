package com.tsm.resell.frontend.model;

import java.util.List;

public record FilterCarteResponse(String message, List<Carte> carte) {
}
