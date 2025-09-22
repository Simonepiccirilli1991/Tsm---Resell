package com.tsm.resell.db.carte.model;

import com.tsm.resell.db.carte.exception.CarteException;
import com.tsm.resell.db.carte.utils.TipoGiocoCarte;
import com.tsm.resell.db.inventario.util.TipoProdotto;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;

@Slf4j
public record AggiungiCarteRequest(@NonNull String nome,@NonNull LocalDateTime dataAcquisto,@NonNull Boolean boxSealed,@NonNull String codice,
                                   @NonNull TipoGiocoCarte tipoGiocoCarte,@NonNull Boolean cartaSingola,@NonNull Boolean cartaGradata,
                                   String valoreGradazione, String enteGradazione,@NonNull TipoProdotto tipoProdotto,
                                   @NonNull Integer quantita,@NonNull Double prezzoSingolo,@NonNull String acquistatoPresso,@NonNull String espansione) {



    private void validateRequest(String requestId){
        // nel caso sia gradata devo avere valorizzati i valori sotto
        if(Boolean.TRUE.equals(cartaGradata)){
            // cehcko valori
            if(ObjectUtils.isEmpty(valoreGradazione) || ObjectUtils.isEmpty(enteGradazione)){
                log.info("Invalid request for requestId: {} , carta gradata missing value",requestId);
                throw new CarteException("InvalidRequest provided for a carta gradata","Invalid Request - CRT01");

            }
        }
    }
}


