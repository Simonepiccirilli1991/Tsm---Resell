package com.tsm.resell.db.inventario.service;


import com.tsm.resell.db.inventario.entity.InventarioAcquisti;
import com.tsm.resell.db.inventario.model.AggiungiInventarioRequest;
import com.tsm.resell.db.inventario.model.AggiungiInventarioResponse;
import com.tsm.resell.db.inventario.repository.InventarioRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AggiungiInventarioService {

    private final InventarioRepo inventarioRepo;


    public AggiungiInventarioResponse aggiungiInventaro(AggiungiInventarioRequest request){

        log.info("AggiungiInventarioService started with raw request: {}",request);

        // controllo se gia esiste
        var checkInv = inventarioRepo.findByNomeAcquisto(request.nomeAcquisto());
        // metodo che gestisce valorizzazzione
        var inventario = (checkInv.isEmpty()) ? valorizzaInventario(request,new InventarioAcquisti(),true) : valorizzaInventario(request,checkInv.get(),false);
        // salvo
        var inv = inventarioRepo.save(inventario);
        // setto resp
        var resp = new AggiungiInventarioResponse("Inventario salvato con successo",inv);
        log.info("Aggiung inventario service ended successfully for {}",request.nomeAcquisto());
        //torno
        return resp;

    }

    private InventarioAcquisti valorizzaInventario(AggiungiInventarioRequest request,InventarioAcquisti inventario,Boolean isNew){

        // giro nuovo inventario
        if(Boolean.TRUE.equals(isNew)){
            log.info("valorizza nuovp inventario per acquisto: {}",request.nomeAcquisto());
            inventario.setNomeAcquisto(request.nomeAcquisto());
            inventario.setCodiceProdotto(request.codiceProdotto());
            inventario.setQuantitaDisponbile(request.quantitaAcquistata());
            inventario.setQuantitaVenduta(0);
            inventario.setGenereProdotto(request.genereProdotto().name());
            inventario.setQuantitaVenduta(0);
            // non mi ricordo se il ser va inizializzato
            inventario.getIdTransazioniAcquisti().add(request.idTransazioneAcquisto());
        }
        // giro update inventario
        else {
            log.info("update inventario per acquisto: {}",request.nomeAcquisto());
            var quantitaDisponibile = inventario.getQuantitaDisponbile() + request.quantitaAcquistata();
            var quantitaAcquistata = inventario.getQuantitaAcquistata() + request.quantitaAcquistata();

            inventario.setQuantitaAcquistata(quantitaAcquistata);
            inventario.setQuantitaDisponbile(quantitaDisponibile);
            inventario.getIdTransazioniAcquisti().add(request.idTransazioneAcquisto());
        }
        // rtorno inventario
        return inventario;
    }
}
