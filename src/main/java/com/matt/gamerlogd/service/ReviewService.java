package com.matt.gamerlogd.service;

import com.matt.gamerlogd.dto.request.ReviewRequestDto;
import com.matt.gamerlogd.dto.response.ReviewResponseDto;
import com.matt.gamerlogd.exception.ResourceNotFoundException;
import com.matt.gamerlogd.model.Game;
import com.matt.gamerlogd.model.Review;
import com.matt.gamerlogd.model.User;
import com.matt.gamerlogd.repository.GameRepository;
import com.matt.gamerlogd.repository.ReviewRepository;
import com.matt.gamerlogd.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final GameRepository gameRepository;

    public ReviewService(ReviewRepository reviewRepository, UserRepository userRepository, GameRepository gameRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.gameRepository = gameRepository;
    }

    @Transactional
    public ReviewResponseDto addReview(Long userId, ReviewRequestDto requestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Utente non trovato con ID: " + userId));

        Game game = gameRepository.findById(requestDto.gameId())
                .orElseThrow(() -> new ResourceNotFoundException("Gioco non trovato con ID: " + requestDto.gameId()));

        Review review = new Review();
        review.setUser(user);
        review.setGame(game);
        review.setRating(requestDto.rating());
        review.setReviewText(requestDto.reviewText());
        review.setPlayStatus(requestDto.playStatus());
        review.setAchievedEnding(requestDto.achievedEnding());

        Review savedReview = reviewRepository.save(review);
        return mapToResponseDto(savedReview);
    }

    @Transactional(readOnly = true)
    public List<ReviewResponseDto> getReviewsByGame(Long gameId) {
        if (!gameRepository.existsById(gameId)) {
            throw new ResourceNotFoundException("Gioco non trovato con ID: " + gameId);
        }

        return reviewRepository.findByGameId(gameId).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    private ReviewResponseDto mapToResponseDto(Review review) {
        return new ReviewResponseDto(
                review.getId(),
                review.getUser().getUsername(),
                review.getGame().getId(),
                review.getGame().getTitle(),
                review.getRating(),
                review.getReviewText(),
                review.getPlayStatus(),
                review.getAchievedEnding(),
                review.getLoggedDate()
        );
    }
}