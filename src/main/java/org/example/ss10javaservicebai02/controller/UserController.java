package org.example.ss10javaservicebai02.controller;

import org.example.ss10javaservicebai02.dto.CreateUserRequest;
import org.example.ss10javaservicebai02.model.User;
import org.example.ss10javaservicebai02.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest req) {
        User u = new User(req.getUsername(), req.getEmail());
        User saved = userRepository.save(u);
        log.info("USER INFO: created user id={}, username={}", saved.getId(), saved.getUsername());
        return ResponseEntity.ok(saved);
    }
}

