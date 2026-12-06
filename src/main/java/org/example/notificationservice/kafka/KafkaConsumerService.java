package org.example.notificationservice.kafka;

import org.example.notificationservice.event.UserEvent;
import org.example.notificationservice.service.EmailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final EmailService emailService;

    public KafkaConsumerService(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "user-events", groupId = "notification-service")
    public void listen(UserEvent event) {

        System.out.println("Получено событие из Kafka:");
        System.out.println("Операция: " + event.getOperation());
        System.out.println("Email: " + event.getEmail());

        emailService.sendUserNotification(
                event.getOperation(),
                event.getEmail()
        );
    }
}