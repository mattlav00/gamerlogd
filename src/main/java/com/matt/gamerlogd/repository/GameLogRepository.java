package com.matt.gamerlogd.repository;

import com.matt.gamerlogd.model.GameLog;
import com.matt.gamerlogd.enums.PlayStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameLogRepository extends JpaRepository<GameLog, Long> {

    // Trova tutti i log (il diario completo) di un determinato utente
    List<GameLog> findByUserId(Long userId);

    // Trova i log di un utente filtrati per stato (es. BACKLOG, PLAYING)
    List<GameLog> findByUserIdAndStatus(Long userId, PlayStatus status);
}