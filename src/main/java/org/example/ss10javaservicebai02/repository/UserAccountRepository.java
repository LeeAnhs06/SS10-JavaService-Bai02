package org.example.ss10javaservicebai02.repository;

import org.example.ss10javaservicebai02.model.UserAccount;
import org.example.ss10javaservicebai02.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUser(User user);
}

