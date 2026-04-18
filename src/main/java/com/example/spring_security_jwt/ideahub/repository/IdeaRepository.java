package com.example.spring_security_jwt.ideahub.repository;

import com.example.spring_security_jwt.ideahub.model.Idea;
import com.example.spring_security_jwt.ideahub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IdeaRepository extends JpaRepository<Idea, Long> {
    List<Idea> findByPostedBy(User user);
    List<Idea> findAllByOrderByIdDesc();
    List<Idea> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrderByIdDesc(String title, String description);
}
