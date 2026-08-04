package com.matt.gamerlogd.dto.request;

import com.matt.gamerlogd.enums.PlayStatus;

public record ReviewRequestDto(
        Long gameId,
        Integer rating,
        String reviewText,
        PlayStatus playStatus,
        String achievedEnding
) {}
