package com.matt.gamerlogd.repository;

import com.matt.gamerlogd.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Trova tutte le recensioni relative a un gioco specifico
    List<Review> findByGameId(Long gameId);

    // Trova tutte le recensioni scritte da un utente specifico
    List<Review> findByUserId(Long userId);
}