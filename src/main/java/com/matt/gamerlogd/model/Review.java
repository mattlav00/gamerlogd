package com.matt.gamerlogd.model;

import com.matt.gamerlogd.enums.PlayStatus;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reviews", uniqueConstraints = {
        // Garantisce che un utente possa avere una sola recensione attiva per singolo gioco
        @UniqueConstraint(columnNames = {"user_id", "game_id"})
})
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relazione: Molte recensioni appartengono a un solo Utente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Relazione: Molte recensioni appartengono a un solo Gioco
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    // Voto da 0.0 a 5.0 (es. 4.5)
    @Column(columnDefinition = "Decimal(2,1)")
    private Double rating;

    @Column(name = "review_text", columnDefinition = "TEXT")
    private String reviewText;

    // Es: "Playing", "Completed", "Dropped", "Plan to Play"
    @Enumerated(EnumType.STRING)
    @Column(name = "play_status", length = 20)
    private PlayStatus playStatus;

    // Utile per tracciare percorsi specifici (es. "Finale B", "Pacifista")
    @Column(name = "achieved_ending", length = 100)
    private String achievedEnding;

    @Column(name = "logged_date")
    private LocalDate loggedDate;

    @PrePersist
    protected void onCreate() {
        if (this.loggedDate == null) {
            this.loggedDate = LocalDate.now();
        }
    }

    public Review() {}

    public Review(User user, Game game, Double rating, String reviewText, PlayStatus playStatus, String achievedEnding, LocalDate loggedDate) {
        this.user = user;
        this.game = game;
        this.rating = rating;
        this.reviewText = reviewText;
        this.playStatus = playStatus;
        this.achievedEnding = achievedEnding;
        this.loggedDate = loggedDate;
    }

    // Getter e Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Game getGame() { return game; }
    public void setGame(Game game) { this.game = game; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public String getReviewText() { return reviewText; }
    public void setReviewText(String reviewText) { this.reviewText = reviewText; }

    public PlayStatus getPlayStatus() { return playStatus; }
    public void setPlayStatus(PlayStatus playStatus) { this.playStatus = playStatus; }

    public String getAchievedEnding() { return achievedEnding; }
    public void setAchievedEnding(String achievedEnding) { this.achievedEnding = achievedEnding; }

    public LocalDate getLoggedDate() { return loggedDate; }
    public void setLoggedDate(LocalDate loggedDate) { this.loggedDate = loggedDate; }
}