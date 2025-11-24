package com.tsm.resell.handler.model;

import java.util.List;

public record FilterCarteResponse(String message, List<Carte> carte) {
}
