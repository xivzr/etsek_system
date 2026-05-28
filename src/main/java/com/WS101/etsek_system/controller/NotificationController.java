package com.WS101.etsek_system.controller;

import com.WS101.etsek_system.model.Notification;
import com.WS101.etsek_system.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")

public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    @PostMapping
    public Notification save(
            @RequestBody Notification notification) {

        return notificationService.save(notification);
    }

    @GetMapping
    public List<Notification> getAll() {
        return notificationService.getAllNotifications();
    }
}