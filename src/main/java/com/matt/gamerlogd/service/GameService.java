package com.matt.gamerlogd.service;

import com.matt.gamerlogd.dto.response.GameResponseDto;
import com.matt.gamerlogd.enums.Genre;
import com.matt.gamerlogd.exception.ResourceNotFoundException;
import com.matt.gamerlogd.model.Game;
import com.matt.gamerlogd.repository.GameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Transactional(readOnly = true)
    public List<GameResponseDto> getAllGames() {
        return gameRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public GameResponseDto getGameById(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gioco non trovato con ID: " + id));

        return mapToResponseDto(game);
    }

    @Transactional(readOnly = true)
    public List<GameResponseDto> getGamesByGenre(Genre genre) {
        return gameRepository.findByGenre(genre).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    // Metodo helper reso pubblico nel caso serva ad altri Service
    public GameResponseDto mapToResponseDto(Game game) {
        return new GameResponseDto(
                game.getId(),
                game.getTitle(),
                game.getDescription(),
                game.getDeveloper(),
                game.getGenre(),
                game.getPlatform(),
                game.getReleaseYear()
        );
    }
}