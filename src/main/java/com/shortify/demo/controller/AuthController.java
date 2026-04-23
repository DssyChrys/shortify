package com.shortify.demo.controller;

import com.shortify.demo.config.JwtUtils;
import com.shortify.demo.dto.AuthResponse;
import com.shortify.demo.dto.UserCreateDto;
import com.shortify.demo.model.User;
import com.shortify.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserCreateDto dto) {

        // le isPresent vérifie si l'Optional contient une valeur parce qu'un Optional vide n'est jamais null, donc la condition est toujours vraie.
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Cet email est déjà utilisé");
        }

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(user);

        String token = jwtUtils.generateToken(dto.getEmail());

        AuthResponse authResponse = new AuthResponse(user.getEmail(), user.getRole(), token);
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserCreateDto dto) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
            );
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email ou mot de passe incorrect");
        }

        User user = userRepository.findByEmail(dto.getEmail()).orElseThrow();
        String token = jwtUtils.generateToken(dto.getEmail());

        AuthResponse authResponse = new AuthResponse(user.getEmail(), user.getRole(), token);

        return ResponseEntity.ok()
                .header("Authorization", "Bearer " + token)
                .body(authResponse);
    }
}
