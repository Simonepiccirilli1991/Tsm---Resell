package com.tsm.resell.db.carte.service;


import com.tsm.resell.db.carte.entity.Carte;
import com.tsm.resell.db.carte.exception.CarteException;
import com.tsm.resell.db.carte.model.FilterCarteRequest;
import com.tsm.resell.db.carte.model.FilterCarteResponse;
import com.tsm.resell.db.carte.repo.CarteRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class FilterCarteService {


    private final CarteRepo carteRepo;



    public FilterCarteResponse filterCarte(FilterCarteRequest request){
        log.info("FilterCarte service started with raw request: {}",request);

        var carte = switch (request){
            // caso trxId
            case FilterCarteRequest i when !ObjectUtils.isEmpty(i.trxId()) -> {
                log.info("Filtering carta for trxId");
                var carta = carteRepo.findByTrxId(i.trxId());
                yield List.of(carta);
            }
            //caso nome
            case FilterCarteRequest i when !ObjectUtils.isEmpty(i.nome()) -> {
                log.info("Filtering carta for nome");
                yield carteRepo.findByNome(i.nome());
            }
            // caso GenereProdotto
            case FilterCarteRequest i when !ObjectUtils.isEmpty(i.genereProdotto()) -> {
                log.info("Filtering carta for GenereProdtto");
                yield carteRepo.findByGenereProdotto(i.genereProdotto().name());
            }
            // caso fascia prezzo
            case FilterCarteRequest i when !ObjectUtils.isEmpty(i.prezzoStart()) && !ObjectUtils.isEmpty(i.prezzoEnd()) -> {
                log.info("Filtering carta for fascia prezzo");
                yield  carteRepo.findByFasciaPrezzo(i.prezzoStart(), i.prezzoEnd());
            }
            // case fascia date
            case FilterCarteRequest i when !ObjectUtils.isEmpty(i.dataStart()) && !ObjectUtils.isEmpty(i.dataEnd()) -> {
                log.info("Filtering carta per date");
                yield carteRepo.findByDataAcquisto(i.dataStart().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),i.dataEnd().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            }
            // default va solo in exception
            default -> {
                log.info("No match case found for filtering carte");
                throw new CarteException("Error on filtering carte, no match","INVALID_REQUEST for filtering carte");
            }
        };

        var resp = new FilterCarteResponse("Retriving carte filtering successfully", (List<Carte>) carte);
        log.info("FilterCarte service ended successfully");
        return resp;
    }
}
