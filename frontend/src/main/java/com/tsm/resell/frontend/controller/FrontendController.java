package com.tsm.resell.frontend.controller;

import com.tsm.resell.frontend.client.OrchestratorClient;
import com.tsm.resell.frontend.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class FrontendController {

    private final OrchestratorClient orchestratorClient;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/carte/aggiungi")
    public String aggiungiCartaForm(Model model) {
        // Initialize an empty request object for the form
        // Note: You might need to handle default values or nulls in the template
        // For simplicity, passing a raw object here, but in real app, might need a
        // specific DTO for form binding
        // or ensure AggiungiCarteRequest has a suitable constructor/builder for empty
        // init if needed.
        // Records are immutable, so we might need a form backing bean or just handle
        // fields individually.
        // For this example, let's assume we bind to fields directly or use a mutable
        // DTO if needed.
        // Since AggiungiCarteRequest is a record, we can't instantiate it empty easily
        // if it has non-null checks.
        // Let's create a mutable DTO for the form or just pass null and handle in
        // thymeleaf?
        // Better: Create a Form DTO or just use the record if we can populate it.
        // For now, let's just show the page.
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
