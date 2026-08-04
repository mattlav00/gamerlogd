package com.matt.gamerlogd.dto.response;

import java.time.LocalDateTime;

public record ReviewResponseDto(
        Long id,
        String authorUsername, // Ci basta sapere chi l'ha scritta, non ci serve tutto l'oggetto User
        Long gameId,
        String gameTitle,
        Integer rating,
        String text,
        LocalDateTime createdAt
) {}
