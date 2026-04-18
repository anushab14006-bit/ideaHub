package com.example.spring_security_jwt.ideahub.controller;

import com.example.spring_security_jwt.ideahub.model.Idea;
import com.example.spring_security_jwt.ideahub.model.JoinRequest;
import com.example.spring_security_jwt.ideahub.model.User;
import com.example.spring_security_jwt.ideahub.repository.IdeaRepository;
import com.example.spring_security_jwt.ideahub.repository.JoinRequestRepository;
import com.example.spring_security_jwt.ideahub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
public class RequestController {

    private final JoinRequestRepository joinRequestRepository;
    private final IdeaRepository ideaRepository;
    private final UserRepository userRepository;

    private User getAuthenticatedUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/{ideaId}/join")
    public ResponseEntity<?> joinIdea(@PathVariable Long ideaId) {
        User user = getAuthenticatedUser();
        Idea idea = ideaRepository.findById(ideaId).orElse(null);
        if (idea == null) return ResponseEntity.notFound().build();

        if (idea.getPostedBy().getId().equals(user.getId())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Cannot join your own idea"));
        }

        if (joinRequestRepository.findByIdeaAndUser(idea, user).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Already requested"));
        }

        JoinRequest req = new JoinRequest();
        req.setIdea(idea);
        req.setUser(user);
        req.setStatus("pending");
        joinRequestRepository.save(req);
        return ResponseEntity.ok(Map.of("message", "Join request sent successfully"));
    }

    @GetMapping("/idea/{ideaId}")
    public ResponseEntity<?> getRequestsForIdea(@PathVariable Long ideaId) {
        User user = getAuthenticatedUser();
        Idea idea = ideaRepository.findById(ideaId).orElse(null);
        if (idea == null || !idea.getPostedBy().getId().equals(user.getId())) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(joinRequestRepository.findByIdea(idea));
    }
    
    @GetMapping("/my")
    public ResponseEntity<?> getMyRequests() {
        User user = getAuthenticatedUser();
        return ResponseEntity.ok(joinRequestRepository.findByUser(user));
    }

    @PutMapping("/{requestId}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long requestId, @RequestBody Map<String, String> payload) {
        User user = getAuthenticatedUser();
        JoinRequest req = joinRequestRepository.findById(requestId).orElse(null);
        if (req == null) return ResponseEntity.notFound().build();

        if (!req.getIdea().getPostedBy().getId().equals(user.getId())) {
            return ResponseEntity.status(403).build();
        }

        String newStatus = payload.get("status");
        if ("accepted".equals(newStatus) || "rejected".equals(newStatus)) {
            req.setStatus(newStatus);
            joinRequestRepository.save(req);
            return ResponseEntity.ok(req);
        }
        return ResponseEntity.badRequest().build();
    }
}
