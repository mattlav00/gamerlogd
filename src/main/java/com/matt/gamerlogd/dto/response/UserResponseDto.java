package com.matt.gamerlogd.dto.response;

public record UserResponseDto(
        Long id,
        String username,
        String email
) {}