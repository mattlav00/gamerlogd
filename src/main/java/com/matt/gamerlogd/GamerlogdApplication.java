package com.matt.gamerlogd;

import com.matt.gamerlogd.model.Game;
import com.matt.gamerlogd.repository.GameRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class GamerlogdApplication {

    public static void main(String[] args) {
        SpringApplication.run(GamerlogdApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(GameRepository gameRepository) {
        return args -> {
            // Inseriamo un primo gioco di prova
            if (gameRepository.count() == 0) {
                Game testGame = new Game(
                        "Silent Hill 2",
                        "Konami",
                        LocalDate.of(2001, 9, 24),
                        "Horror",
                        "http://example.com/cover.jpg",
                        false
                );
                gameRepository.save(testGame);
                System.out.println(">>> Gioco salvato con successo nel DB! ID: " + testGame.getId());
            }
        };
    }
}
