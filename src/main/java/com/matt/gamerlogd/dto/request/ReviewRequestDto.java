package com.matt.gamerlogd.dto.request;

public record ReviewRequestDto(
        Long gameId,
        Integer rating,
        String text
) {}
