package com.matt.gamerlogd.model;

import com.matt.gamerlogd.enums.PlayStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "game_logs")
public class GameLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relazione Molti-a-Uno con User: un utente può avere molti log
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Relazione Molti-a-Uno con Game: un gioco può essere in molti log
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    // Salviamo l'Enum come stringa nel DB per leggibilità (es. "COMPLETED", "PLAYING")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PlayStatus status;

    @Column(name = "hours_played")
    private Integer hoursPlayed;

    // Utile per ordinare il feed o il diario dal più recente
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Metodo eseguito automaticamente da Hibernate prima di inserire il record nel DB
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // Costruttore vuoto richiesto da JPA
    public GameLog() {
    }

    // --- GETTER E SETTER ---
    // (Se hai configurato Lombok nel pom.xml, puoi cancellare i getter/setter
    // e aggiungere l'annotazione @Data o @Getter/@Setter sopra la classe)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Game getGame() { return game; }
    public void setGame(Game game) { this.game = game; }

    public PlayStatus getStatus() { return status; }
    public void setStatus(PlayStatus status) { this.status = status; }

    public Integer getHoursPlayed() { return hoursPlayed; }
    public void setHoursPlayed(Integer hoursPlayed) { this.hoursPlayed = hoursPlayed; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}