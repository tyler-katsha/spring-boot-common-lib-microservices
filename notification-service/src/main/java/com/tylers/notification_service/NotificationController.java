package com.tylers.notification_service;

import com.tylers.common.ApiResponse;
import com.tylers.common.OrderPlacedEvent;
import com.tylers.common.PageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/order-placed")
    public ResponseEntity<ApiResponse<?>> orderPlacedNotification(@RequestBody OrderPlacedEvent event) {

        // simulate sending an email with spring email or resend or SMS with twilio

        log.info("Creating notification...");

        Notification notification = notificationService.storeNotification(Notification.builder()
                .notificationId(UUID.randomUUID())
                .orderId(event.orderId())
                .recipientEmail(event.customerEmail())
                .message("Order placed for product #" + event.productId())
                .status(Notification.NotificationStatus.SENT)
                .sentAt(Instant.now())
                .build());

        log.info("Notification created ID: [{}]",notification.getNotificationId());
        return ResponseEntity.ok(ApiResponse.ok(notification));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<Notification>>> findAll(@RequestParam(name = "page", defaultValue = "0") int page, @RequestParam(name = "size", defaultValue = "10") int size){
        return ResponseEntity
                .ok(ApiResponse.ok(notificationService.findAll(page,size)));
    }
}
