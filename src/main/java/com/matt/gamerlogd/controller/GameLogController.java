package com.matt.gamerlogd.controller;

import com.matt.gamerlogd.dto.request.GameLogRequestDto;
import com.matt.gamerlogd.dto.response.GameLogResponseDto;
import com.matt.gamerlogd.service.GameLogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/logs")
public class GameLogController {

    private final GameLogService gameLogService;

    public GameLogController(GameLogService gameLogService) {
        this.gameLogService = gameLogService;
    }

    // Endpoint: GET /api/users/1/logs
    @GetMapping
    public ResponseEntity<List<GameLogResponseDto>> getUserLogs(@PathVariable Long userId) {
        return ResponseEntity.ok(gameLogService.getUserGameLogs(userId));
    }

    // Endpoint: POST /api/users/1/logs
    @PostMapping
    public ResponseEntity<GameLogResponseDto> addGameToLog(
            @PathVariable Long userId,
            @RequestBody GameLogRequestDto requestDto) {

        GameLogResponseDto createdLog = gameLogService.addGameToLog(userId, requestDto);
        // Restituisce 201 Created quando la risorsa viene salvata con successo
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLog);
    }
}