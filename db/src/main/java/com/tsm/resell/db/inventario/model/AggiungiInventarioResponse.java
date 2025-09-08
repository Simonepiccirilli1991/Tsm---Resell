package com.tsm.resell.db.inventario.model;

import com.tsm.resell.db.inventario.entity.InventarioAcquisti;

public record AggiungiInventarioResponse(String msg, InventarioAcquisti acquistoInventario) {
}
