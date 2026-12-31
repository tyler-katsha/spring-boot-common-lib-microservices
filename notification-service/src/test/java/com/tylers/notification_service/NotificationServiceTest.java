package com.tylers.notification_service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @InjectMocks
    private NotificationService notificationService;

    @DisplayName("Find all Successfully")
    @Test
    void findAllSuccessfully(){

        var result = notificationService.findAll(0,10);

        assertNotNull(result);
        assertNotNull(result.content());
        assertEquals(3,result.content().size());
        assertEquals(10,result.size());
        assertEquals(1,result.totalPages());
        assertTrue(result.last());
    }

    @DisplayName("Find all Successfully [No content]")
    @Test
    void findAllNoContent(){

        var result = notificationService.findAll(0,0);

        assertNotNull(result);
        assertNotNull(result.content());
        assertEquals(0,result.content().size());
        assertEquals(0,result.size());
        assertFalse(result.last());
    }

    @DisplayName("Store Notification Successfully")
    @Test
    void storeNotificationSuccessfully(){

        Notification mockNotification = Notification.builder()
                .orderId(UUID.randomUUID())
                .notificationId(UUID.randomUUID())
                .message("Random message")
                .status(Notification.NotificationStatus.SENT)
                .recipientEmail("mockEmail@gmail.com")
                .sentAt(Instant.now())
                .build();

        var result = notificationService.storeNotification(mockNotification);

        assertNotNull(result);
        assertEquals(4,notificationService.findAll(0,5).content().size());
        assertEquals("Random message",result.getMessage());
        assertEquals("SENT",result.getStatus().toString());
        assertEquals("mockEmail@gmail.com",result.getRecipientEmail());
    }

    @DisplayName("Store Notification [Input Field is null] throws ISE")
    @Test
    void storeNotificationInputFieldIsNullThrowsISE(){

        assertThrows(IllegalStateException.class,
                () -> notificationService.storeNotification(null));
    }
}