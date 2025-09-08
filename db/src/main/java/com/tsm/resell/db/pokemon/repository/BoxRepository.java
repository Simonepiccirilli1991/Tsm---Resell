package com.tsm.resell.db.pokemon.repository;


import com.tsm.resell.db.pokemon.entity.AcquistoPokemonBox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BoxRepository extends JpaRepository<AcquistoPokemonBox,Long> {

    List<AcquistoPokemonBox> findByNome(String nome);
    List<AcquistoPokemonBox> findByCodice(String codice);
}
