package com.tylers.notification_service;

import com.tylers.common.PageResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>(List.of(
            Notification.builder()
                    .recipientEmail("test1@gmail.com")
                    .notificationId(UUID.randomUUID())
                    .orderId(UUID.randomUUID())
                    .message("Order placed #" + UUID.randomUUID())
                    .status(Notification.NotificationStatus.SENT)
                    .sentAt(Instant.now())
                    .build(),
            Notification.builder()
                    .recipientEmail("test2@gmail.com")
                    .notificationId(UUID.randomUUID())
                    .orderId(UUID.randomUUID())
                    .message("Insufficient funds #" +UUID.randomUUID())
                    .status(Notification.NotificationStatus.SENT)
                    .sentAt(Instant.now())
                    .build(),
            Notification.builder()
                    .recipientEmail("test3@gmail.com")
                    .notificationId(UUID.randomUUID())
                    .orderId(UUID.randomUUID())
                    .message("Order will arrive within 24 hours #" +UUID.randomUUID())
                    .status(Notification.NotificationStatus.FAILED)
                    .sentAt(Instant.now())
                    .build()
    ));

    public PageResponse<Notification> findAll(int page, int size){
        return PageResponse.of(notifications,page,size);
    }

    public Notification storeNotification(Notification notification) {
        if(notification == null)
            throw new IllegalStateException("Request cannot be null");

        notifications.add(notification);
        return notification;
    }
}
