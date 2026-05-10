package com.example.pc1_practica.service;

import com.example.pc1_practica.domain.User;
import com.example.pc1_practica.dto.*;
import com.example.pc1_practica.exception.BadRequestException;
import com.example.pc1_practica.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public ResponseUserDto register(RequestUserDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("Ya existe un usuario con el email: " + dto.getEmail());
        }

        User user = User.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        User saved = userRepository.save(user);
        return new ResponseUserDto(saved.getId());
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new com.example.pc1_practica.exception.ResourceNotFoundException(
                        "Usuario no encontrado con id: " + id));
    }
}
