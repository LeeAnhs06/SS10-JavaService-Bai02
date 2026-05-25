package org.example.ss10javaservicebai02.controller;

import org.example.ss10javaservicebai02.dto.CreateAccountRequest;
import org.example.ss10javaservicebai02.model.UserAccount;
import org.example.ss10javaservicebai02.model.User;
import org.example.ss10javaservicebai02.repository.UserAccountRepository;
import org.example.ss10javaservicebai02.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private static final Logger log = LoggerFactory.getLogger(AccountController.class);

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public AccountController(UserRepository userRepository, UserAccountRepository accountRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    @PostMapping
    public ResponseEntity<?> createAccount(@RequestBody CreateAccountRequest req) {
        Optional<User> userOpt = userRepository.findById(req.getUserId());
        if (userOpt.isEmpty()) {
            log.warn("ACCOUNT WARN: user not found, userId={}", req.getUserId());
            return ResponseEntity.badRequest().body("User not found");
        }

        UserAccount acc = new UserAccount(userOpt.get(), req.getBalance());
        UserAccount saved = accountRepository.save(acc);
        log.info("ACCOUNT INFO: created account id={} for userId={} balance={}", saved.getId(), req.getUserId(), saved.getBalance());
        return ResponseEntity.ok(saved);
    }
}

