package com.tsm.resell.db.carte.service;


import com.tsm.resell.db.carte.entity.Carte;
import com.tsm.resell.db.carte.model.AggiungiCarteRequest;
import com.tsm.resell.db.carte.model.AggiungiCarteResponse;
import com.tsm.resell.db.carte.repo.CarteRepo;
import com.tsm.resell.db.inventario.model.AggiungiInventarioRequest;
import com.tsm.resell.db.inventario.service.AggiungiInventarioService;
import com.tsm.resell.db.inventario.util.CarteUtils;
import com.tsm.resell.db.inventario.util.GenereProdotto;
import com.tsm.resell.db.inventario.util.TipoProdotto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class AggiungiCarteService {


    private final CarteRepo carteRepo;
    private final AggiungiInventarioService aggiungiInventarioService;
    private final CarteUtils carteUtils;

    @Transactional
    public AggiungiCarteResponse aggiungiCarteService(AggiungiCarteRequest request){
        var tracingId = UUID.randomUUID().toString();
        log.info("AggiungiCarteService started with raw request: {} , and tracingId: {}",request,tracingId);


        //mappo request su entity
        var entity =(Carte) carteUtils.mapRequestToEntity(request, Carte.class,tracingId);
        // calcolo il totale
        var totale = request.quantita() * request.prezzoSingolo();
        // calcolo trxId
        var trxId = ("CRT_" + entity.getNome() +"_" + entity.getDataAcquisto());
        // mappo su entity
        entity.setPrezzoTotale(totale);
        entity.setTrxId(trxId);

        // TODO: devo vedere se il mapper rimappa gli enum come string su entity
        IO.println(entity);
        // salvo a db
        var carta = carteRepo.save(entity);
        // setto response
        var resp = new AggiungiCarteResponse("Salvataggio avvenuto con successo",carta);
        // devo aggiungere ad invetario
        aggiungiAdInventario(carta,tracingId);

        log.info("AggiungiCarteService ended successfully for tracingId: {}",tracingId);
        return resp;
    }

    private void aggiungiAdInventario(Carte carta,String tracingId){

        log.info("aggiungiAdInventario started for tracingId: {}",tracingId);
        var inventario = new AggiungiInventarioRequest(carta.getNome(),carta.getCodice(),
                carta.getQuantita(), GenereProdotto.valueOf(carta.getGenereProdotto()),
                TipoProdotto.valueOf(carta.getTipoProdotto()),carta.getTrxId());

        aggiungiInventarioService.aggiungiInventaro(inventario);
        log.info("aggiungiAdInventario ended successfully for tracingId: {}",tracingId);
    }
}
