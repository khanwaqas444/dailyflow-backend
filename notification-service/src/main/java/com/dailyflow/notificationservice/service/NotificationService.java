
package com.dailyflow.notificationservice.service;

import com.dailyflow.notificationservice.dto.NotificationRequest;
import com.dailyflow.notificationservice.dto.NotificationResponse;
import com.dailyflow.notificationservice.entity.Notification;
import com.dailyflow.notificationservice.repository.NotificationRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(
            NotificationRepository repository) {
        this.repository = repository;
    }

    public NotificationResponse createNotification(
            NotificationRequest request) {

        Notification notification = new Notification();

        notification.setUserId(request.getUserId());
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setType(request.getType());

        Notification saved = repository.save(notification);

        return convertToResponse(saved);
    }

    public List<NotificationResponse> getUserNotifications(
            Long userId) {

        return repository
                .findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public List<NotificationResponse> getUnreadNotifications(
            Long userId) {

        return repository
                .findByUserIdAndReadStatusOrderByCreatedAtDesc(
                        userId, false)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public long getUnreadCount(Long userId) {
        return repository.countByUserIdAndReadStatus(
                userId, false);
    }

    public NotificationResponse markAsRead(Long notificationId) {

        Notification notification = repository.findById(notificationId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Notification not found"));

        notification.setReadStatus(true);

        Notification updated = repository.save(notification);

        return convertToResponse(updated);
    }

    private NotificationResponse convertToResponse(
            Notification notification) {

        return new NotificationResponse(
                notification.getId(),
                notification.getUserId(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getType(),
                notification.isReadStatus(),
                notification.getCreatedAt());
    }
}
