package com.example.spring_security_jwt.ideahub.controller;

import com.example.spring_security_jwt.ideahub.model.Idea;
import com.example.spring_security_jwt.ideahub.model.IdeaLike;
import com.example.spring_security_jwt.ideahub.model.User;
import com.example.spring_security_jwt.ideahub.repository.IdeaLikeRepository;
import com.example.spring_security_jwt.ideahub.repository.IdeaRepository;
import com.example.spring_security_jwt.ideahub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ideas")
@RequiredArgsConstructor
public class IdeaController {

    private final IdeaRepository ideaRepository;
    private final UserRepository userRepository;
    private final IdeaLikeRepository ideaLikeRepository;

    private User getAuthenticatedUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    private int calculateMatchPercentage(String userSkills, String requiredSkills) {
        if (requiredSkills == null || requiredSkills.isBlank()) return 100;
        if (userSkills == null || userSkills.isBlank()) return 0;
        
        java.util.Set<String> uSkills = java.util.Arrays.stream(userSkills.split(","))
            .map(String::trim).map(String::toLowerCase).collect(java.util.stream.Collectors.toSet());
        
        List<String> rSkills = java.util.Arrays.stream(requiredSkills.split(","))
            .map(String::trim).map(String::toLowerCase).filter(s -> !s.isEmpty()).toList();
            
        if (rSkills.isEmpty()) return 100;
        
        int matchCount = 0;
        for (String r : rSkills) {
            for (String u : uSkills) {
                if (u.contains(r) || r.contains(u)) {
                    matchCount++;
                    break;
                }
            }
        }
        return (int) Math.round((double) matchCount / rSkills.size() * 100);
    }

    private Map<String, Object> mapIdeaWithMatch(Idea idea, User user) {
        Map<String, Object> m = new java.util.HashMap<>();
        m.put("id", idea.getId());
        m.put("title", idea.getTitle());
        m.put("description", idea.getDescription());
        m.put("requiredSkills", idea.getRequiredSkills());
        m.put("likesCount", idea.getLikesCount());
        m.put("postedBy", Map.of("name", idea.getPostedBy().getName()));
        
        if (user != null) {
            m.put("matchPercentage", calculateMatchPercentage(user.getSkills(), idea.getRequiredSkills()));
        }
        return m;
    }

    @GetMapping
    public ResponseEntity<?> getAllIdeas() {
        User user = null;
        try { user = getAuthenticatedUser(); } catch(Exception e){}
        final User fUser = user;
        List<Map<String, Object>> res = ideaRepository.findAllByOrderByIdDesc()
                .stream().map(i -> mapIdeaWithMatch(i, fUser)).toList();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchIdeas(@RequestParam String query) {
        User user = null;
        try { user = getAuthenticatedUser(); } catch(Exception e){}
        final User fUser = user;
        
        List<Map<String, Object>> res = ideaRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrderByIdDesc(query, query)
                .stream().map(i -> mapIdeaWithMatch(i, fUser)).toList();
        return ResponseEntity.ok(res);
    }

    @PostMapping
    public ResponseEntity<?> createIdea(@RequestBody Idea idea) {
        User user = getAuthenticatedUser();
        idea.setPostedBy(user);
        idea.setLikesCount(0);
        return ResponseEntity.ok(ideaRepository.save(idea));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getIdeasByUser(@PathVariable Long userId) {
        User target = userRepository.findById(userId).orElse(null);
        if (target == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(ideaRepository.findByPostedBy(target));
    }

    @PostMapping("/{ideaId}/like")
    @Transactional
    public ResponseEntity<?> likeIdea(@PathVariable Long ideaId) {
        User user = getAuthenticatedUser();
        Idea idea = ideaRepository.findById(ideaId).orElse(null);
        if (idea == null) return ResponseEntity.notFound().build();

        if (ideaLikeRepository.existsByIdeaAndUser(idea, user)) {
            ideaLikeRepository.deleteByIdeaAndUser(idea, user);
            idea.setLikesCount(idea.getLikesCount() - 1);
        } else {
            IdeaLike like = new IdeaLike();
            like.setIdea(idea);
            like.setUser(user);
            ideaLikeRepository.save(like);
            idea.setLikesCount(idea.getLikesCount() + 1);
        }
        ideaRepository.save(idea);
        return ResponseEntity.ok(Map.of("likesCount", idea.getLikesCount()));
    }
}
