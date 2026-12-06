package org.example.notificationservice.controller;

import org.example.notificationservice.service.EmailService;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/api/notifications/send")
    public String sendNotification(
            @RequestParam String operation,
            @RequestParam String email
    ) {
        emailService.sendUserNotification(operation, email);

        return "Уведомление отправлено";
    }
}