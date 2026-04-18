package com.example.spring_security_jwt.ideahub.controller;

import com.example.spring_security_jwt.ideahub.model.User;
import com.example.spring_security_jwt.ideahub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null) {
            user.setPassword(null); // Don't expose password hash
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }
}
