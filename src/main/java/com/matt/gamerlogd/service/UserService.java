package com.matt.gamerlogd.service;

import com.matt.gamerlogd.dto.response.UserResponseDto;
import com.matt.gamerlogd.exception.ResourceNotFoundException;
import com.matt.gamerlogd.model.User;
import com.matt.gamerlogd.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUserProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Utente non trovato con ID: " + userId));

        // Mappatura manuale dell'utente in uscita
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }
}