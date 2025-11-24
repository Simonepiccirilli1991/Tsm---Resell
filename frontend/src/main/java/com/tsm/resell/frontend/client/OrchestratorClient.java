package com.tsm.resell.frontend.client;

import com.tsm.resell.frontend.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class OrchestratorClient {

    private final RestTemplate restTemplate;

    @Value("${orchestrator.service.url}")
    private String orchestratorServiceUrl;

    public AggiungiCarteResponse aggiungiCarta(AggiungiCarteRequest request) {
        return restTemplate.postForObject(orchestratorServiceUrl + "/api/v1/handler/carte/aggiungi", request,
                AggiungiCarteResponse.class);
    }

    public FilterCarteResponse filterCarte(FilterCarteRequest request) {
        return restTemplate.postForObject(orchestratorServiceUrl + "/api/v1/handler/carte/filtering", request,
                FilterCarteResponse.class);
    }

    public RetriveInventarioResponse retriveInventario(RetriveInventaroRequest request) {
        return restTemplate.postForObject(orchestratorServiceUrl + "/api/v1/handler/inventario/filtering", request,
                RetriveInventarioResponse.class);
    }
}
