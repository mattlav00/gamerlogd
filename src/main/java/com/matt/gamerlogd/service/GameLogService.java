package com.matt.gamerlogd.service;

import com.matt.gamerlogd.dto.request.GameLogRequestDto;
import com.matt.gamerlogd.dto.response.GameLogResponseDto;
import com.matt.gamerlogd.dto.response.GameResponseDto;
import com.matt.gamerlogd.exception.ResourceNotFoundException;
import com.matt.gamerlogd.model.Game;
import com.matt.gamerlogd.model.GameLog;
import com.matt.gamerlogd.model.User;
import com.matt.gamerlogd.repository.GameLogRepository;
import com.matt.gamerlogd.repository.GameRepository;
import com.matt.gamerlogd.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameLogService {

    private final GameLogRepository gameLogRepository;
    private final UserRepository userRepository;
    private final GameRepository gameRepository;

    public GameLogService(GameLogRepository gameLogRepository, UserRepository userRepository, GameRepository gameRepository) {
        this.gameLogRepository = gameLogRepository;
        this.userRepository = userRepository;
        this.gameRepository = gameRepository;
    }

    @Transactional
    public GameLogResponseDto addGameToLog(Long userId, GameLogRequestDto requestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Utente non trovato con ID: " + userId));

        Game game = gameRepository.findById(requestDto.gameId())
                .orElseThrow(() -> new ResourceNotFoundException("Gioco non trovato con ID: " + requestDto.gameId()));

        GameLog gameLog = new GameLog();
        gameLog.setUser(user);
        gameLog.setGame(game);
        gameLog.setStatus(requestDto.status());
        gameLog.setHoursPlayed(requestDto.hoursPlayed() != null ? requestDto.hoursPlayed() : 0);

        GameLog savedLog = gameLogRepository.save(gameLog);
        return mapToResponseDto(savedLog);
    }

    @Transactional(readOnly = true)
    public List<GameLogResponseDto> getUserGameLogs(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("Utente non trovato con ID: " + userId);
        }

        return gameLogRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    private GameLogResponseDto mapToResponseDto(GameLog gameLog) {
        Game game = gameLog.getGame();

        GameResponseDto gameDto = new GameResponseDto(
                game.getId(),
                game.getTitle(),
                game.getDescription(),
                game.getDeveloper(),
                game.getGenre(),
                game.getPlatform(),
                game.getReleaseYear()
        );

        return new GameLogResponseDto(
                gameLog.getId(),
                gameDto,
                gameLog.getStatus(),
                gameLog.getHoursPlayed(),
                gameLog.getCreatedAt()
        );
    }
}