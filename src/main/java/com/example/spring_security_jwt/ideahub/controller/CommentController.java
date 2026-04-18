package com.example.spring_security_jwt.ideahub.controller;

import com.example.spring_security_jwt.ideahub.model.Comment;
import com.example.spring_security_jwt.ideahub.model.Idea;
import com.example.spring_security_jwt.ideahub.model.User;
import com.example.spring_security_jwt.ideahub.repository.CommentRepository;
import com.example.spring_security_jwt.ideahub.repository.IdeaRepository;
import com.example.spring_security_jwt.ideahub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    
    private final CommentRepository commentRepository;
    private final IdeaRepository ideaRepository;
    private final UserRepository userRepository;

    private User getAuthenticatedUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping("/idea/{ideaId}")
    public ResponseEntity<?> getCommentsForIdea(@PathVariable Long ideaId) {
        Idea idea = ideaRepository.findById(ideaId).orElse(null);
        if (idea == null) return ResponseEntity.notFound().build();
        
        List<Map<String, Object>> comments = commentRepository.findByIdeaOrderByCreatedAtDesc(idea)
            .stream().map(c -> {
                Map<String, Object> m = new java.util.HashMap<>();
                m.put("id", c.getId());
                m.put("content", c.getContent());
                m.put("createdAt", c.getCreatedAt().toString());
                m.put("postedBy", c.getPostedBy().getName());
                return m;
            }).collect(Collectors.toList());
            
        return ResponseEntity.ok(comments);
    }

    @PostMapping("/idea/{ideaId}")
    public ResponseEntity<?> postComment(@PathVariable Long ideaId, @RequestBody Map<String, String> payload) {
        User user = getAuthenticatedUser();
        Idea idea = ideaRepository.findById(ideaId).orElse(null);
        if (idea == null) return ResponseEntity.notFound().build();

        String content = payload.get("content");
        if (content == null || content.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Content cannot be empty"));
        }

        Comment comment = new Comment();
        comment.setIdea(idea);
        comment.setPostedBy(user);
        comment.setContent(content.trim());
        commentRepository.save(comment);

        return ResponseEntity.ok(Map.of(
            "id", comment.getId(),
            "content", comment.getContent(),
            "createdAt", comment.getCreatedAt().toString(),
            "postedBy", comment.getPostedBy().getName()
        ));
    }
}
