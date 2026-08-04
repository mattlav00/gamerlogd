package com.matt.gamerlogd.repository;

import com.matt.gamerlogd.model.Game;
import com.matt.gamerlogd.enums.Genre; // Assicurati di importare l'Enum corretto
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    // Passiamo l'Enum Genre al posto della String
    List<Game> findByGenre(Genre genre);

    List<Game> findByTitleContainingIgnoreCase(String title);
}