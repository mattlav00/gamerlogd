package com.matt.gamerlogd.dto.request;

import com.matt.gamerlogd.enums.PlayStatus;

public record GameLogRequestDto(
        Long gameId,
        PlayStatus status,
        Integer hoursPlayed
) {}
