package com.tsm.resell.db.pokemon.repository;

import com.tsm.resell.db.pokemon.entity.AcquistoPokemonCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<AcquistoPokemonCard,Long> {

    List<AcquistoPokemonCard> findByNome(String nome);
    List<AcquistoPokemonCard> findByCodice(String codice);
}
