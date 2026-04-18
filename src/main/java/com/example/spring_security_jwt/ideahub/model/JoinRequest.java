package com.example.spring_security_jwt.ideahub.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class JoinRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "idea_id", nullable = false)
    private Idea idea;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    private String status = "pending"; // pending, accepted, rejected
}
