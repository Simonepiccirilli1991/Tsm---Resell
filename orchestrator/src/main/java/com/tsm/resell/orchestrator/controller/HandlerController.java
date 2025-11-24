package com.tsm.resell.orchestrator.controller;

import com.tsm.resell.orchestrator.client.DbClient;
import com.tsm.resell.orchestrator.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/handler")
@RequiredArgsConstructor
public class HandlerController {

    private final DbClient dbClient;

    @PostMapping("carte/aggiungi")
    public ResponseEntity<AggiungiCarteResponse> aggiungiCarta(@RequestBody AggiungiCarteRequest request) {
        return ResponseEntity.ok(dbClient.aggiungiCarta(request));
    }

    @PostMapping("carte/filtering")
    public ResponseEntity<FilterCarteResponse> filterCarte(@RequestBody FilterCarteRequest request) {
        return ResponseEntity.ok(dbClient.filterCarte(request));
    }

    @PostMapping("inventario/filtering")
    public ResponseEntity<RetriveInventarioResponse> retriveInventario(@RequestBody RetriveInventaroRequest request) {
        return ResponseEntity.ok(dbClient.retriveInventario(request));
    }
}
