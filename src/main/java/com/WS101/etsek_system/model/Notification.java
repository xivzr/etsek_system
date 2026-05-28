package com.WS101.etsek_system.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notifications")

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String content;

    private boolean readStatus;
}