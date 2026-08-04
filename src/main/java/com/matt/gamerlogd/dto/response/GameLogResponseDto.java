package com.matt.gamerlogd.dto.response;

import com.matt.gamerlogd.enums.PlayStatus;
import java.time.LocalDateTime;

public record GameLogResponseDto(
        Long id,
        GameResponseDto game, // Nidifichiamo il DTO del gioco per avere il titolo e l'immagine
        PlayStatus status,
        Integer hoursPlayed,
        LocalDateTime createdAt
) {}
