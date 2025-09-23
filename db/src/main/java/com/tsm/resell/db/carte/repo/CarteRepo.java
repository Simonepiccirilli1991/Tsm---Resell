package com.tsm.resell.db.carte.repo;

import com.tsm.resell.db.carte.entity.Carte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarteRepo extends JpaRepository<Carte,Integer> {


    Optional<Carte> findByTrxId(String trxId);

    @Query(value = "SELECT * FROM carte i when i.dataAcquisto >= :dataStart AND i.dataAcquisto <= :dataEnd",nativeQuery = true)
    List<Carte> findByDataAcquisto(@Param("dataStart") String dataStart,
                                   @Param("dataEnd") String dataEnd);

    @Query(value = "SELECT * FROM carte i when i.prezzoSingolo >= :prezzoStart AND i.prezzoSingolo <= :prezzoEnd",nativeQuery = true)
    List<Carte> findByFasciaPrezzo(@Param("prezzoStart") Double prezzoStart,
                                   @Param("prezzoEnd") Double prezzoEnd);

    List<Carte> findByNome(String nome);


    List<Carte> findByGenereProdotto(String genereProdotto);
}

