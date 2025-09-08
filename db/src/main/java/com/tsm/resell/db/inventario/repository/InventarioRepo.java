package com.tsm.resell.db.inventario.repository;

import com.tsm.resell.db.inventario.entity.InventarioAcquisti;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventarioRepo extends JpaRepository<InventarioAcquisti,Long> {

    Optional<InventarioAcquisti> findByCodiceProdotto(String codiceProdotto);

    Optional<InventarioAcquisti> findByNomeAcquisto(String nomeAcqusito);
}
