package com.tsm.resell.db.pokemon.service;

import com.tsm.resell.db.inventario.model.AggiungiInventarioRequest;
import com.tsm.resell.db.inventario.model.AggiungiInventarioResponse;
import com.tsm.resell.db.inventario.service.AggiungiInventarioService;
import com.tsm.resell.db.inventario.util.GenereProdotto;
import com.tsm.resell.db.pokemon.entity.AcquistoPokemonBox;
import com.tsm.resell.db.pokemon.model.AcquistoPokemonBoxRequest;
import com.tsm.resell.db.pokemon.model.AggiungiPokemonResponse;
import com.tsm.resell.db.pokemon.repository.BoxRepository;
import com.tsm.resell.db.pokemon.utils.MapperReqToDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class AggiungiAcquistoPokemonBoxService {

    private final BoxRepository boxRepository;
    private final MapperReqToDto mapper;
    private final AggiungiInventarioService aggiungiInventarioService;


    @Transactional
    public AggiungiPokemonResponse aggiungiPokemonBoxService(AcquistoPokemonBoxRequest request){

        log.info("AggiungiPokemonBoxService started with raw request: {}",request);
        // mappo requesto su dto
        //TODO: nel mapper va gestito il cambio ora da localDate a Stringa
        var acquisto = (AcquistoPokemonBox) mapper.mapRequestToDto(request,AcquistoPokemonBox.class);
        log.info("E stato mappato l'acquisto : {}",acquisto);

        //salvo acquisto
        var acquistoUp = boxRepository.save(acquisto);

        // salvo in inventario
        var inventario = new AggiungiInventarioRequest(acquisto.getNome(), acquisto.getCodice(), request.quantita(), GenereProdotto.POKEMON_BOX);
        aggiungiInventarioService.aggiungiInventaro(inventario);

        // setto response
        var response  = new AggiungiPokemonResponse("Acquisto aggiunto con successo",acquistoUp);
        log.info("AggiungPokemonBoxService ended successfully");

        return response;

}
