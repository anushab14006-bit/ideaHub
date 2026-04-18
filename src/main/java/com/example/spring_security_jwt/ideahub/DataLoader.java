package com.example.spring_security_jwt.ideahub;

import com.example.spring_security_jwt.ideahub.model.Idea;
import com.example.spring_security_jwt.ideahub.model.User;
import com.example.spring_security_jwt.ideahub.repository.IdeaRepository;
import com.example.spring_security_jwt.ideahub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final IdeaRepository ideaRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User user1 = new User();
            user1.setName("Alice");
            user1.setEmail("alice@example.com");
            user1.setPassword(passwordEncoder.encode("password"));
            user1.setSkills("Java, Spring Boot");
            userRepository.save(user1);

            User user2 = new User();
            user2.setName("Bob");
            user2.setEmail("bob@example.com");
            user2.setPassword(passwordEncoder.encode("password"));
            user2.setSkills("React, Next.js");
            userRepository.save(user2);

            Idea idea1 = new Idea();
            idea1.setTitle("IdeaHub Platform");
            idea1.setDescription("A platform for sharing and collaborating on project ideas. Looking for frontend help!");
            idea1.setRequiredSkills("React, TailwindCSS");
            idea1.setPostedBy(user1);
            ideaRepository.save(idea1);
            
            Idea idea2 = new Idea();
            idea2.setTitle("AI Chatbot for E-commerce");
            idea2.setDescription("An intelligent assistant to help customers find products quickly.");
            idea2.setRequiredSkills("Python, PyTorch, Node.js");
            idea2.setPostedBy(user2);
            ideaRepository.save(idea2);
        }
    }
}
