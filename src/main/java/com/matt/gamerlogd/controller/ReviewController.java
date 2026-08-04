package com.matt.gamerlogd.controller;

import com.matt.gamerlogd.dto.request.ReviewRequestDto;
import com.matt.gamerlogd.dto.response.ReviewResponseDto;
import com.matt.gamerlogd.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // Endpoint per leggere le recensioni sotto la pagina di un gioco
    // GET /api/games/1/reviews
    @GetMapping("/games/{gameId}/reviews")
    public ResponseEntity<List<ReviewResponseDto>> getReviewsByGame(@PathVariable Long gameId) {
        return ResponseEntity.ok(reviewService.getReviewsByGame(gameId));
    }

    // Endpoint per l'utente che pubblica una recensione
    // POST /api/users/1/reviews
    @PostMapping("/users/{userId}/reviews")
    public ResponseEntity<ReviewResponseDto> addReview(
            @PathVariable Long userId,
            @RequestBody ReviewRequestDto requestDto) {

        ReviewResponseDto createdReview = reviewService.addReview(userId, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReview);
    }
}