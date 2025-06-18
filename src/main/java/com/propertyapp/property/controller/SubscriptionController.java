package com.propertyapp.property.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;


@RestController
@RequestMapping("/api/subscription")
public class SubscriptionController {

    @Autowired
    private AppUserRepository userRepository;

    @PostMapping("/create-checkout-session")
    public Map<String, String> createCheckoutSession(@RequestParam String userId) throws StripeException {
        String priceId = "price_1RZ4rwGbctOVHD78BSXN9g6e";

        SessionCreateParams params = SessionCreateParams.builder()
            .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
            .setSuccessUrl("http://localhost:8083/api/subscription/success?userId=" + userId)
            .setCancelUrl("http://localhost:8083/api/subscription/cancel")
            .addLineItem(
                SessionCreateParams.LineItem.builder()
                    .setQuantity(1L)
                    .setPrice(priceId)
                    .build()
            )
            .build();

        Session session = Session.create(params);
        Map<String, String> response = new HashMap<>();
        response.put("checkoutUrl", session.getUrl());

        return response;
    }

    @GetMapping("/success")
    public ResponseEntity<String> handleSuccess(@RequestParam String userId) {
        AppUser user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("user not found"));
        user.setSubscribed(true);
        user.setSubscriptionStartDate(LocalDate.now());
        user.setSubscriptionEndDate(LocalDate.now().plusDays(30));
        userRepository.save(user);
        return ResponseEntity.ok("Subscription activated");
    }

    @GetMapping("/cancel")
    public ResponseEntity<String> handleCancel() {
        return ResponseEntity.ok("Subscription canceled");
    }
}
