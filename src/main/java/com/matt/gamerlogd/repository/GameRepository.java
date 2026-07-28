package com.matt.gamerlogd.repository;

import com.matt.gamerlogd.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    // Spring genera automaticamente la query SQL per questa firma
    List<Game> findByGenre(String genre);

    List<Game> findByTitleContainingIgnoreCase(String title);
}
