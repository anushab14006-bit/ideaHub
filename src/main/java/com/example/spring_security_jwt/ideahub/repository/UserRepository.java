package com.example.spring_security_jwt.ideahub.repository;

import com.example.spring_security_jwt.ideahub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
