package com.example.spring_security_jwt.ideahub.repository;

import com.example.spring_security_jwt.ideahub.model.Comment;
import com.example.spring_security_jwt.ideahub.model.Idea;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByIdeaOrderByCreatedAtDesc(Idea idea);
}
