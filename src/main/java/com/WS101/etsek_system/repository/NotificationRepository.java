package com.WS101.etsek_system.repository;

import com.WS101.etsek_system.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}