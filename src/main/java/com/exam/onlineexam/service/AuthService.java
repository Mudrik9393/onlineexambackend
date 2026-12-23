package com.exam.onlineexam.service;

import com.exam.onlineexam.dto.LoginRequest;
import com.exam.onlineexam.dto.LoginResponse;
import com.exam.onlineexam.entity.User;
import com.exam.onlineexam.repository.UserRepository;
import com.exam.onlineexam.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Invalid username or password"));

        if (!passwordEncoder.matches(
                request.getPassword(), user.getPassword())) {

            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtService.generateToken(user.getUsername());

       return new LoginResponse(
        user.getId(),
        token,
        user.getUsername(),
        user.getRole().name()
);
    }
}
