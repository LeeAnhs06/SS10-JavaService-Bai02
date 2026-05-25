package org.example.ss10javaservicebai02.repository;

import org.example.ss10javaservicebai02.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}

