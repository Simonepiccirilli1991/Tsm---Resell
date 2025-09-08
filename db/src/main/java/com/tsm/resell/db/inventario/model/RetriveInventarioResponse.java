package com.tsm.resell.db.inventario.model;

import com.tsm.resell.db.inventario.entity.InventarioAcquisti;

import java.util.List;

public record RetriveInventarioResponse(List<InventarioAcquisti> acquisti) {
}
