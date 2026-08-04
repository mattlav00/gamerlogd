package com.matt.gamerlogd.controller;

import com.matt.gamerlogd.dto.response.GameResponseDto;
import com.matt.gamerlogd.enums.Genre;
import com.matt.gamerlogd.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // Endpoint: GET /api/games
    @GetMapping
    public ResponseEntity<List<GameResponseDto>> getAllGames() {
        return ResponseEntity.ok(gameService.getAllGames());
    }

    // Endpoint: GET /api/games/1
    @GetMapping("/{id}")
    public ResponseEntity<GameResponseDto> getGameById(@PathVariable Long id) {
        return ResponseEntity.ok(gameService.getGameById(id));
    }

    // Endpoint: GET /api/games/genre/RPG
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<GameResponseDto>> getGamesByGenre(@PathVariable Genre genre) {
        return ResponseEntity.ok(gameService.getGamesByGenre(genre));
    }
}