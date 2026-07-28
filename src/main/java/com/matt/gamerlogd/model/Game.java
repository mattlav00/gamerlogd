package com.matt.gamerlogd.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 100)
    private String developer;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(length = 50)
    private String genre;

    @Column(name = "cover_image_url")
    private String coverImageUrl;

    @Column(name = "is_multiplayer")
    private Boolean isMultiplayer = false;

    // Costruttore vuoto (richiesto da JPA)
    public Game() {}

    // Costruttore completo
    public Game(String title, String developer, LocalDate releaseDate, String genre, String coverImageUrl, Boolean isMultiplayer) {
        this.title = title;
        this.developer = developer;
        this.releaseDate = releaseDate;
        this.genre = genre;
        this.coverImageUrl = coverImageUrl;
        this.isMultiplayer = isMultiplayer;
    }

    // Getter e Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDeveloper() { return developer; }
    public void setDeveloper(String developer) { this.developer = developer; }

    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getCoverImageUrl() { return coverImageUrl; }
    public void setCoverImageUrl(String coverImageUrl) { this.coverImageUrl = coverImageUrl; }

    public Boolean getIsMultiplayer() { return isMultiplayer; }
    public void setIsMultiplayer(Boolean isMultiplayer) { this.isMultiplayer = isMultiplayer; }
}
