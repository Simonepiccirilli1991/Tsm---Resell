package com.tsm.resell.db.carte.controller;

import com.tsm.resell.db.carte.model.AggiungiCarteRequest;
import com.tsm.resell.db.carte.model.AggiungiCarteResponse;
import com.tsm.resell.db.carte.service.AggiungiCarteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/carte")
@RequiredArgsConstructor
public class CarteController {


    private final AggiungiCarteService aggiungiCarteService;

    @PostMapping("aggiungi")
    public ResponseEntity<AggiungiCarteResponse> aggiungiCarta(@RequestBody AggiungiCarteRequest request){
        return ResponseEntity.ok(aggiungiCarteService.aggiungiCarteService(request));
    }
}
