package com.tsm.resell.orchestrator.client;

import com.tsm.resell.orchestrator.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class DbClient {

    private final RestTemplate restTemplate;

    @Value("${db.service.url}")
    private String dbServiceUrl;

    public AggiungiCarteResponse aggiungiCarta(AggiungiCarteRequest request) {
        return restTemplate.postForObject(dbServiceUrl + "/api/v1/carte/aggiungi", request,
                AggiungiCarteResponse.class);
    }

    public FilterCarteResponse filterCarte(FilterCarteRequest request) {
        return restTemplate.postForObject(dbServiceUrl + "/api/v1/carte/filtering", request, FilterCarteResponse.class);
    }

    public RetriveInventarioResponse retriveInventario(RetriveInventaroRequest request) {
        return restTemplate.postForObject(dbServiceUrl + "/api/v1/inventario/filtering", request,
                RetriveInventarioResponse.class);
    }
}
