package org.example.ss10javaservicebai02.service;

import org.example.ss10javaservicebai02.model.OrderEntity;
import org.example.ss10javaservicebai02.model.User;
import org.example.ss10javaservicebai02.model.UserAccount;
import org.example.ss10javaservicebai02.repository.OrderRepository;
import org.example.ss10javaservicebai02.repository.UserAccountRepository;
import org.example.ss10javaservicebai02.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;
    private final OrderRepository orderRepository;

    public PaymentService(UserRepository userRepository, UserAccountRepository accountRepository, OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public String pay(Long orderId, Long userId, Double amount) {
        try {
            Optional<User> userOpt = userRepository.findById(userId);
            if (userOpt.isEmpty()) {
                log.warn("PAYMENT WARN: user not found, userId={}", userId);
                return "User not found";
            }

            Optional<OrderEntity> orderOpt = orderRepository.findById(orderId);
            if (orderOpt.isEmpty()) {
                log.warn("PAYMENT WARN: order not found, orderId={}", orderId);
                return "Order not found";
            }

            OrderEntity order = orderOpt.get();
            User user = userOpt.get();

            if (!order.getUser().getId().equals(user.getId())) {
                log.warn("PAYMENT WARN: order does not belong to user, orderId={}, userId={}", orderId, userId);
                return "Order does not belong to user";
            }

            if ("PAID".equalsIgnoreCase(order.getStatus())) {
                log.warn("PAYMENT WARN: order already paid, orderId={}", orderId);
                return "Order already paid";
            }

            if (amount != null && amount == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Optional<UserAccount> accOpt = accountRepository.findByUser(user);
            if (accOpt.isEmpty()) {
                log.warn("PAYMENT WARN: account not found for userId={}", userId);
                return "Account not found";
            }

            UserAccount account = accOpt.get();

            if (account.getBalance() < amount) {
                log.warn("PAYMENT WARN: insufficient balance, userId={}, balance={}, amount={}", userId, account.getBalance(), amount);
                return "Insufficient balance";
            }

            account.setBalance(account.getBalance() - amount);
            accountRepository.save(account);

            order.setStatus("PAID");
            orderRepository.save(order);

            log.info("PAYMENT INFO: payment successful, orderId={}, userId={}, amount={}", orderId, userId, amount);
            return "Payment successful";
        } catch (RuntimeException e) {
            log.error("PAYMENT ERROR: unexpected error during payment, orderId={}, userId={}", orderId, userId, e);
            throw e;
        }
    }
}

