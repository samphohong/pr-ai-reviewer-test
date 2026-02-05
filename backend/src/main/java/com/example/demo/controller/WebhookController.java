package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhooks")
public class WebhookController {

    @PostMapping("/github")
    public ResponseEntity<String> handleGithubWebhook(
            @RequestHeader(value = "X-GitHub-Event", required = false) String event,
            @RequestHeader(value = "X-GitHub-Delivery", required = false) String deliveryId,
            @RequestBody(required = false) String payload
    ) {
        System.out.println("=== GitHub Webhook Received ===");
        System.out.println("event = " + event);
        System.out.println("deliveryId = " + deliveryId);

        if (payload != null) {
            int len = Math.min(payload.length(), 300);
            System.out.println("payload(0~" + len + ") = " + payload.substring(0, len));
        } else {
            System.out.println("payload is null");
        }

        return ResponseEntity.ok("ok");
    }
}
