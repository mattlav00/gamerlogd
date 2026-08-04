package com.matt.gamerlogd.dto.response;

import com.matt.gamerlogd.enums.PlayStatus;
import java.time.LocalDate;

public record ReviewResponseDto(
        Long id,
        String authorUsername,
        Long gameId,
        String gameTitle,
        Integer rating,
        String reviewText,
        PlayStatus playStatus,
        String achievedEnding,
        LocalDate loggedDate
) {}
