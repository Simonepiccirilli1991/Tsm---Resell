package com.tsm.resell.db.inventario.controller;


import com.tsm.resell.db.inventario.model.RetriveInventarioResponse;
import com.tsm.resell.db.inventario.model.RetriveInventaroRequest;
import com.tsm.resell.db.inventario.service.RetriveInventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/inventario")
@RequiredArgsConstructor
public class InventarioController {



    private final RetriveInventarioService retriveInventarioService;

    @PostMapping("filtering")
    public ResponseEntity<RetriveInventarioResponse> retriveInventario(@RequestBody RetriveInventaroRequest request){
        return ResponseEntity.ok(retriveInventarioService.retriveInventario(request));
    }
}
