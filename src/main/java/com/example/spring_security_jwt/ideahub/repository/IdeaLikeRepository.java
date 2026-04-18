package com.example.spring_security_jwt.ideahub.repository;

import com.example.spring_security_jwt.ideahub.model.IdeaLike;
import com.example.spring_security_jwt.ideahub.model.Idea;
import com.example.spring_security_jwt.ideahub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface IdeaLikeRepository extends JpaRepository<IdeaLike, Long> {
    Optional<IdeaLike> findByIdeaAndUser(Idea idea, User user);
    boolean existsByIdeaAndUser(Idea idea, User user);
    void deleteByIdeaAndUser(Idea idea, User user);
}
