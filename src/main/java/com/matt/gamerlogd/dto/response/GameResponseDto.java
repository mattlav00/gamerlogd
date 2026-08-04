package com.matt.gamerlogd.dto.response;

import com.matt.gamerlogd.enums.Genre;
import com.matt.gamerlogd.enums.Platform;

public record GameResponseDto(
        Long id,
        String title,
        String description,
        String developer,
        Genre genre,
        Platform platform,
        int releaseYear
) {}
