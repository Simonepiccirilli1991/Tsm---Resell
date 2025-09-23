package com.tsm.resell.db.carte.model;

import com.tsm.resell.db.carte.entity.Carte;

import java.util.List;

public record FilterCarteResponse(String message, List<Carte> carte) {
}
