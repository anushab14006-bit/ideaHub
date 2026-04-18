package com.example.spring_security_jwt.ideahub.repository;

import com.example.spring_security_jwt.ideahub.model.JoinRequest;
import com.example.spring_security_jwt.ideahub.model.Idea;
import com.example.spring_security_jwt.ideahub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface JoinRequestRepository extends JpaRepository<JoinRequest, Long> {
    List<JoinRequest> findByIdea(Idea idea);
    List<JoinRequest> findByUser(User user);
    Optional<JoinRequest> findByIdeaAndUser(Idea idea, User user);
}
