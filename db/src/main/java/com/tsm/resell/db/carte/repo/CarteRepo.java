package com.tsm.resell.db.carte.repo;

import com.tsm.resell.db.carte.entity.Carte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarteRepo extends JpaRepository<Carte,Integer> {
}
