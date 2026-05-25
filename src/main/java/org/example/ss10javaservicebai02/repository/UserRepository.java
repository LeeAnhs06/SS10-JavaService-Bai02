package org.example.ss10javaservicebai02.repository;

import org.example.ss10javaservicebai02.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

