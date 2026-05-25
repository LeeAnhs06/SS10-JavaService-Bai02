package org.example.ss10javaservicebai02.controller;

import org.example.ss10javaservicebai02.dto.CreateOrderRequest;
import org.example.ss10javaservicebai02.model.OrderEntity;
import org.example.ss10javaservicebai02.model.User;
import org.example.ss10javaservicebai02.repository.OrderRepository;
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
@RequestMapping("/api/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public OrderController(UserRepository userRepository, OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest req) {
        Optional<User> userOpt = userRepository.findById(req.getUserId());
        if (userOpt.isEmpty()) {
            log.warn("ORDER WARN: user not found, userId={}", req.getUserId());
            return ResponseEntity.badRequest().body("User not found");
        }

        OrderEntity o = new OrderEntity(userOpt.get(), req.getTotalAmount(), "PENDING");
        OrderEntity saved = orderRepository.save(o);
        log.info("ORDER INFO: created order id={} userId={} totalAmount={} status={}", saved.getId(), req.getUserId(), saved.getTotalAmount(), saved.getStatus());
        return ResponseEntity.ok(saved);
    }
}

