package com.tsm.resell.db.inventario.repository;

import com.tsm.resell.db.inventario.entity.InventarioAcquisti;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventarioRepo extends JpaRepository<InventarioAcquisti, Long> {

    Optional<InventarioAcquisti> findByCodiceProdotto(String codiceProdotto);

    Optional<InventarioAcquisti> findByNomeAcquisto(String nomeAcquisto);

    @Query(value = "SELECT * FROM inventario_acquisti i WHERE i.nomeAcquisto = :nomeAcquisto", nativeQuery = true)
    List<InventarioAcquisti> findAllByNome(@Param("nomeAcquisto") String nome);

    List<InventarioAcquisti> findByGenereProdotto(String genereProdotto);
}
