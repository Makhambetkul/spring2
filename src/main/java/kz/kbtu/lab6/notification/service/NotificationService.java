package kz.kbtu.lab6.notification.service;

import kz.kbtu.lab6.common.event.PostCreatedEvent;
import kz.kbtu.lab6.notification.entity.Notification;
import kz.kbtu.lab6.notification.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @KafkaListener(
            topics = "${app.kafka.topics.posts}",
            groupId = "notification-group",
            containerFactory = "postCreatedEventKafkaListenerContainerFactory"
    )
    public void consumePostCreated(PostCreatedEvent event) {
        Notification notification = new Notification();
        notification.setPostId(event.postId());
        notification.setUserId(event.userId());
        notification.setMessage("New post published by user %s".formatted(event.userId()));
        notification.setCreatedAt(event.timestamp());
        notificationRepository.save(notification);

        log.info("Sending push notification to followers of user {} - new post {}",
                event.userId(), event.postId());
    }
}
