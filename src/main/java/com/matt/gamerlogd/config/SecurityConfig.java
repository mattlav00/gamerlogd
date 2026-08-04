package com.matt.gamerlogd.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disabilitiamo il CSRF perché useremo token JWT (stateless) e non sessioni web
                .csrf(AbstractHttpConfigurer::disable)
                // Abilitiamo il CORS che abbiamo configurato nell'altra classe
                .cors(cors -> {})
                // Regole di autorizzazione
                .authorizeHttpRequests(auth -> auth
                        // Temporaneamente permettiamo tutto per testare i Controller
                        // In futuro qui metteremo .requestMatchers("/api/games/**").permitAll() e autenticheremo il resto
                        .requestMatchers("/api/**").permitAll()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}