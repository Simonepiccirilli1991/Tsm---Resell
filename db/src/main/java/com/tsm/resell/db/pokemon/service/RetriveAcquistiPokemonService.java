package com.tsm.resell.db.pokemon.service;

import com.tsm.resell.db.pokemon.entity.Acquisto;
import com.tsm.resell.db.pokemon.entity.AcquistoPokemonBox;
import com.tsm.resell.db.pokemon.entity.AcquistoPokemonCard;
import com.tsm.resell.db.pokemon.model.RetriveAcquistiPokemonRequest;
import com.tsm.resell.db.pokemon.repository.BoxRepository;
import com.tsm.resell.db.pokemon.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class RetriveAcquistiPokemonService {


    private final BoxRepository boxRepository;
    private final CardRepository cardRepository;


    public List<Acquisto> retriveAcquistiPokemon(RetriveAcquistiPokemonRequest request){
        log.info("RetriveAcquistiPokemon service started with raw request: {}",request);

        // filto per casi
        var acquisti = switch (request) {
            // caso nome acquisto
            case RetriveAcquistiPokemonRequest i when !ObjectUtils.isEmpty(i.nomeAcquisto()) -> {
                log.info("Filtering acquisto pokemon for nomeAcquisto");
                var acquistiBox = boxRepository.findByNome(i.nomeAcquisto());
                var acquistiCarte = cardRepository.findByNome(i.nomeAcquisto());
                // rtorno lista
                yield aggiungiLista(acquistiBox,acquistiCarte);
            }
            // caso codice acquisto
            case RetriveAcquistiPokemonRequest i when !ObjectUtils.isEmpty(i.codice()) -> {
                log.info("Filtering acquisto pokemon for codice");
                var acquistiBox = boxRepository.findByCodice(i.codice());
                var acquistiCarte = cardRepository.findByCodice(i.codice());
                // rtorno lista
                yield aggiungiLista(acquistiBox,acquistiCarte);
            }
            // TODO: caso fascia prezzi

            // TODO: caso fascia data

            // default torno tutto
            default -> {
                log.info("Filting no match, returning all");
                var acquistiBox = boxRepository.findAll();
                var acquistiCarte = cardRepository.findAll();
                // rtorno lista
                yield aggiungiLista(acquistiBox,acquistiCarte);
            }
        };

        log.info("RetriveAcquistiPokemon service ended successfully");
        return acquisti;
    }

    private List<Acquisto> aggiungiLista(List<AcquistoPokemonBox> boxs, List<AcquistoPokemonCard> cards){
        var lista = new ArrayList<Acquisto>();
        lista.addAll(boxs);
        lista.addAll(cards);
        return lista;
    }
}
