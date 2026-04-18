package com.example.spring_security_jwt.ideahub.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Idea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(columnDefinition="TEXT")
    private String description;
    private String requiredSkills;
    
    @ManyToOne
    @JoinColumn(name = "posted_by", nullable = false)
    private User postedBy;
    
    private int likesCount = 0;
}
