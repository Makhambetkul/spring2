package kz.kbtu.lab6.notification.repository;

import kz.kbtu.lab6.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
