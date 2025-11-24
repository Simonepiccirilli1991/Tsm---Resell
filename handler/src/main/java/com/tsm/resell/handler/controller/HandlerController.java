package com.tsm.resell.handler.controller;

import com.tsm.resell.handler.client.OrchestratorClient;
import com.tsm.resell.handler.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class HandlerController {

    private final OrchestratorClient orchestratorClient;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/carte/aggiungi")
    public String aggiungiCartaForm(Model model) {
        return "aggiungi-carta";
    }

    @PostMapping("/carte/aggiungi")
    public String aggiungiCartaSubmit(@ModelAttribute AggiungiCarteRequest request, Model model) {
        try {
            AggiungiCarteResponse response = orchestratorClient.aggiungiCarta(request);
            model.addAttribute("message", response.message());
            model.addAttribute("carte", response.carte());
        } catch (Exception e) {
            model.addAttribute("error", "Error adding card: " + e.getMessage());
        }
        return "aggiungi-carta";
    }

    @GetMapping("/carte/filtering")
    public String filterCarteForm(Model model) {
        return "filter-carte";
    }

    @PostMapping("/carte/filtering")
    public String filterCarteSubmit(@ModelAttribute FilterCarteRequest request, Model model) {
        try {
            FilterCarteResponse response = orchestratorClient.filterCarte(request);
            model.addAttribute("carteList", response.carte());
        } catch (Exception e) {
            model.addAttribute("error", "Error filtering cards: " + e.getMessage());
        }
        return "filter-carte";
    }

    @GetMapping("/inventario")
    public String inventarioForm(Model model) {
        return "inventario";
    }

    @PostMapping("/inventario")
    public String inventarioSubmit(@ModelAttribute RetriveInventaroRequest request, Model model) {
        try {
            RetriveInventarioResponse response = orchestratorClient.retriveInventario(request);
            model.addAttribute("acquistiList", response.acquisti());
        } catch (Exception e) {
            model.addAttribute("error", "Error retrieving inventory: " + e.getMessage());
        }
        return "inventario";
    }
}
