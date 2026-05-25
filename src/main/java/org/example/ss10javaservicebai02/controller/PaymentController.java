package org.example.ss10javaservicebai02.controller;

import org.example.ss10javaservicebai02.dto.PayRequest;
import org.example.ss10javaservicebai02.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/pay")
    public ResponseEntity<?> pay(@RequestBody PayRequest req) {
        try {
            String res = paymentService.pay(req.getOrderId(), req.getUserId(), req.getAmount());
            if (res.startsWith("Payment")) {
                return ResponseEntity.ok(res);
            }
            return ResponseEntity.badRequest().body(res);
        } catch (Exception e) {
            log.error("CONTROLLER ERROR: unexpected error handling pay request", e);
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
}

