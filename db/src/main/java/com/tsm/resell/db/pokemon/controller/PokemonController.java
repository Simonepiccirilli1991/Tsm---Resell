package com.tsm.resell.db.pokemon.controller;

import com.tsm.resell.db.pokemon.model.AcquistoPokemonBoxRequest;
import com.tsm.resell.db.pokemon.model.AggiungiPokemonResponse;
import com.tsm.resell.db.pokemon.service.AggiungiAcquistoPokemonBoxService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/pokemon")
@RequiredArgsConstructor
public class PokemonController {


    private final AggiungiAcquistoPokemonBoxService aggiungiAcquistoPokemonBoxService;



    @PostMapping("aggiungi/box")
    public ResponseEntity<AggiungiPokemonResponse> aggiungiBoxPokemon(@RequestBody AcquistoPokemonBoxRequest request){
        return ResponseEntity.ok(aggiungiAcquistoPokemonBoxService.aggiungiPokemonBoxService(request));
    }
}
