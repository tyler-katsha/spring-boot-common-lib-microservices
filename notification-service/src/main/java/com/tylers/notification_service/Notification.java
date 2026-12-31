package com.tylers.notification_service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    private UUID notificationId;
    private UUID orderId;
    private String recipientEmail;
    private String message;
    private NotificationStatus status;
    private Instant sentAt;

    enum NotificationStatus {
        SENT,FAILED
    }
}
