package com.example.todo_api.service;

import com.example.todo_api.dto.request.LoginRequest;
import com.example.todo_api.dto.request.RegisterRequest;
import com.example.todo_api.dto.response.AuthResponse;
import com.example.todo_api.entity.User;
import com.example.todo_api.exception.UsernameAlreadyExistsException;
import com.example.todo_api.repository.UserRepository;
import com.example.todo_api.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByUsername(req.username()))
            throw new UsernameAlreadyExistsException("Username já em uso");

        User user = User.builder()
                .username(req.username())
                .password(passwordEncoder.encode(req.password()))
                .build();

        userRepository.save(user);

        return new AuthResponse(jwtService.generateToken(user));
    }

    public AuthResponse login(LoginRequest req) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username(), req.password()));

        User user = userRepository.findByUsername(req.username()).orElseThrow();

        return new AuthResponse(jwtService.generateToken(user));
    }
}
