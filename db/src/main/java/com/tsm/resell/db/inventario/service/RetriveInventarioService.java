package com.tsm.resell.db.inventario.service;

import com.tsm.resell.db.inventario.model.RetriveInventarioResponse;
import com.tsm.resell.db.inventario.model.RetriveInventaroRequest;
import com.tsm.resell.db.inventario.repository.InventarioRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
@Slf4j
@RequiredArgsConstructor
public class RetriveInventarioService {

    private final InventarioRepo inventarioRepo;

    public RetriveInventarioResponse retriveInventario(RetriveInventaroRequest request) {
        log.info("RetriveInventaroService start with raw request: {}", request);

        var inventario = switch (request) {
            // caso nome
            case RetriveInventaroRequest i when !ObjectUtils.isEmpty(i.nome()) -> {
                log.info("filtering ivnentario for nome");
                yield inventarioRepo.findAllByNome(i.nome());
            }
            // caso tipo genere
            case RetriveInventaroRequest i when !ObjectUtils.isEmpty(i.genereProdotto()) -> {
                log.info("Filtering inventario for genere prodotto");
                yield inventarioRepo.findByGenereProdotto(i.genereProdotto().name());
            }
            // TODO: filto per costo

            // TODO: filtra per data

            // retrivo tutto
            default -> {
                log.info("Filtering inventario no match, returning all");
                yield inventarioRepo.findAll();
            }
        };
        var resp = new RetriveInventarioResponse(inventario);
        log.info("RetriveInventarioService ended successfully");

        return resp;
    }
}
