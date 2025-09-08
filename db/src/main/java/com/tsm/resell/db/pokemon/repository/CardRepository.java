package com.tsm.resell.db.pokemon.repository;

import com.tsm.resell.db.pokemon.entity.AcquistoPokemonCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends JpaRepository<AcquistoPokemonCard,Long> {
}
