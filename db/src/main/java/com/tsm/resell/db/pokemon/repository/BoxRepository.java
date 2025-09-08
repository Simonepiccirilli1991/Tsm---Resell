package com.tsm.resell.db.pokemon.repository;


import com.tsm.resell.db.pokemon.entity.AcquistoPokemonBox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoxRepository extends JpaRepository<AcquistoPokemonBox,Long> {
}
